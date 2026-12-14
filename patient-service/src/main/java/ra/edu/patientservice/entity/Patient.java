package ra.edu.patientservice.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "patients")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String fullName;
    private LocalDate dateOfBirth;
    private String gender;
    private String phoneNumber;
    @Column(nullable = false) private String address;
    @Column(columnDefinition = "TEXT") private String medicalHistory;

    public Patient(String fullName, LocalDate dateOfBirth, String gender, String phoneNumber, String address, String medicalHistory) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.medicalHistory = medicalHistory;
    }
}
