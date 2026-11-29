package com.famicare.FamicareBackend.iam.domain.model.aggregates;

import com.famicare.FamicareBackend.iam.domain.model.entities.Role;
import com.famicare.FamicareBackend.iam.domain.model.valueobjects.EmailAddress;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "iam_users")
@Getter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false)
    private LocalDate birthDate;

    @Embedded
    private EmailAddress email;

    @Column(nullable = false, length = 255)
    private String passwordHash;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "iam_user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    public User(String firstName, String lastName, LocalDate birthDate, String email, String passwordHash, List<Role> roles) {
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.birthDate = birthDate;
        this.email = new EmailAddress(email);
        this.passwordHash = passwordHash;
        if (roles != null) {
            this.roles.addAll(roles);
        }
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    public void updatePasswordHash(String newPasswordHash) {
        this.passwordHash = newPasswordHash;
        this.updatedAt = Instant.now();
    }

    public void updateProfile(String firstName, String lastName, LocalDate birthDate, String email) {
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        if (birthDate != null) {
            this.birthDate = birthDate;
        }
        this.email = new EmailAddress(email);
        this.updatedAt = Instant.now();
    }
}
