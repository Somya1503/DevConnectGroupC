package com.devconnect.DevConnect.dto.project;
import com.devconnect.DevConnect.model.Project;
import java.time.LocalDateTime; import java.util.List;
public class ProjectResponseDTO {
 private Long projectId; private String projectTitle; private String projectDescription; private List<String> skills; private Long projectOwnerId; private String gitHubUrl; private LocalDateTime projectCreatedAt;
 public static ProjectResponseDTO from(Project p){ ProjectResponseDTO d=new ProjectResponseDTO(); d.projectId=p.getProjectId(); d.projectTitle=p.getProjectTitle(); d.projectDescription=p.getProjectDescription(); d.skills=p.getSkills(); d.projectOwnerId=p.getProjectOwner()==null?null:p.getProjectOwner().getId(); d.gitHubUrl=p.getGitHubUrl(); d.projectCreatedAt=p.getProjectCreatedAt(); return d; }
 public Long getProjectId(){return projectId;} public String getProjectTitle(){return projectTitle;} public String getProjectDescription(){return projectDescription;} public List<String> getSkills(){return skills;} public Long getProjectOwnerId(){return projectOwnerId;} public String getGitHubUrl(){return gitHubUrl;} public LocalDateTime getProjectCreatedAt(){return projectCreatedAt;}
}
