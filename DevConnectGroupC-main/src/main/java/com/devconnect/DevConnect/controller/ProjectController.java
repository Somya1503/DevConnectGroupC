package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.project.*; import com.devconnect.DevConnect.service.ProjectService; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/v1/projects") public class ProjectController {
 private final ProjectService service; public ProjectController(ProjectService service){this.service=service;}
 @GetMapping public ResponseEntity<List<ProjectResponseDTO>> all(){return ResponseEntity.ok(service.getAllProjects());}
 @GetMapping("/{projectId}") public ResponseEntity<ProjectResponseDTO> one(@PathVariable Long projectId){return service.getProjectById(projectId).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @GetMapping("/search") public ResponseEntity<List<ProjectResponseDTO>> search(@RequestParam String skill){return ResponseEntity.ok(service.getProjectBySkill(skill));}
 @GetMapping("/developer/{developerId}") public ResponseEntity<List<ProjectResponseDTO>> byDeveloper(@PathVariable Long developerId){return ResponseEntity.ok(service.getProjectByDeveloperId(developerId));}
 @PostMapping public ResponseEntity<ProjectResponseDTO> create(@RequestBody CreateProjectRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(r));}
 @PutMapping("/{projectId}") public ResponseEntity<ProjectResponseDTO> replace(@PathVariable Long projectId,@RequestBody UpdateProjectRequest r){return ResponseEntity.ok(service.replaceProject(projectId,r));}
 @PatchMapping("/{projectId}") public ResponseEntity<ProjectResponseDTO> patch(@PathVariable Long projectId,@RequestBody Map<String,Object> values){return ResponseEntity.ok(service.updateProject(projectId,values));}
}
