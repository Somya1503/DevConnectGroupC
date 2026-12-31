package com.devconnect.DevConnect.service;
import com.devconnect.DevConnect.dto.project.*; import java.util.*;
public interface ProjectService {
 List<ProjectResponseDTO> getAllProjects(); Optional<ProjectResponseDTO> getProjectById(Long id); List<ProjectResponseDTO> getProjectBySkill(String skill); List<ProjectResponseDTO> getProjectByDeveloperId(Long developerId); ProjectResponseDTO createProject(CreateProjectRequest request); ProjectResponseDTO replaceProject(Long id,UpdateProjectRequest request); ProjectResponseDTO updateProject(Long id,Map<String,Object> updates);
}
