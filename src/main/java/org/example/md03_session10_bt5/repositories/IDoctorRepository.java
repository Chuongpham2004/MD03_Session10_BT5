package org.example.md03_session10_bt5.repositories;

import org.example.md03_session10_bt5.models.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDoctorRepository extends JpaRepository<Doctor, Long> {

}
