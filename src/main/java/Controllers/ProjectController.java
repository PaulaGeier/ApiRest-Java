package Controllers;

import Entities.Project;
import Services.IProjectService;
import Util.APIResponse;
import Util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.ConstraintViolationException;

import javax.swing.text.html.parser.Entity;
import java.util.List;


@RestController
@RequestMapping(path = "/api/v1/project")
public class ProjectController {
    @Autowired
    private IProjectService projectService;

    @GetMapping
    public ResponseEntity<APIResponse<List<Project>>> getAllProjects() {
        List<Project> projects = projectService.findAll();

        return projects.isEmpty()
                ? ResponseUtil.notFound("No se encontraron proyectos")
                : ResponseUtil.success(projects);
    }

    @GetMapping("{id}")
    public ResponseEntity<APIResponse<Project>> getProjectByid(@PathVariable("id") Long id) {
        return projectService.exists(id) ? ResponseUtil.success(projectService.findById(id)) : ResponseUtil.notFound("No se encontro el proyecto con id ", id);
    }

    @PostMapping
    public ResponseEntity<APIResponse<Project>> createProject(@RequestBody Project project) {
        return projectService.exists(project.getId()) ? ResponseUtil.badRequest("Ya existe un proyecto con id ", project.getId()) : ResponseUtil.success(projectService.save(project));
    }

    @PutMapping("{id")
    public ResponseEntity<APIResponse<Project>> updateProject(@PathVariable("id") Long id, @RequestBody Project project) {
        if (!projectService.exists(id)) {
            return Util.ResponseUtil.badRequest("No existe el proyecto con el id ", id);
        }

        project.setId(id);
        Project updateProject = projectService.save(project);
        return ResponseUtil.success(updateProject);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<APIResponse<Project>> deleteProject(@PathVariable("id") Long id) {
        if (projectService.exists(id)) {
            projectService.delete(id);
            return ResponseUtil.successDeleted("Se elimino el proyecto con el id ", id);

        } else {
            return ResponseUtil.badRequest("No se encontro el proyecto con el id ", id);
        }
    }
}
