package ra.edu.doctorservice.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Table(name = "doctors") @Getter @Setter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    @Column(nullable = false) private String specialization;
    @Column(nullable = false) private Integer experienceYears;
    @Column(nullable = false, unique = true) private String email;
    @Column(nullable = false) private Boolean status = true;

    public Doctor(String name, String specialization, Integer experienceYears, String email, Boolean status) {
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.email = email;
        this.status = status == null ? true : status;
    }
}
