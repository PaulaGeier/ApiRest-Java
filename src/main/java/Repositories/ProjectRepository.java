package Repositories;

import Entities.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByDueDateNotNullOrderByDueDate();

    List<Project> findByDueDateNull();

    List<Project> findByDueDateNotNullAndDoneTrueOrderByDueDate();

    List<Project> findByDueDateNotNullAndDoneTrue();

    List<Project> findByDueDateNotNullAndDoneFalseOrderByDueDate();

    List<Project> findByDueDateNotNullAndDoneFalse();
}
