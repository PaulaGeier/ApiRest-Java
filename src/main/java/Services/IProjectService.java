package Services;

import Entities.Project;

import java.util.List;

public interface IProjectService {

    List<Project> findAll();

    Project findById(Long id);

    boolean exists(Long id);

    Project save(Project project);

    void delete(Long id);
}

