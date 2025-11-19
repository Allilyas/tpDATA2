package ma.ilyas.exemplepatient.service;

import ma.ilyas.exemplepatient.entities.Consultation;
import ma.ilyas.exemplepatient.entities.Doctor;
import ma.ilyas.exemplepatient.entities.Patient;
import ma.ilyas.exemplepatient.entities.RendezVous;

import java.util.List;

public interface HospitalService {
    Patient savePatient(Patient patient);
    Doctor saveDoctor(Doctor doctor);
    Consultation saveConsultation(Consultation consultation);
    RendezVous saveRendezVous(RendezVous rendezVous);


    List<Patient> findAllPatient();
    List<Doctor> findAllDoctor();
    List<Consultation> findAllConsultation();
    List<RendezVous> findAllRendezVous();
}
