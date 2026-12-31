package com.devconnect.DevConnect.dto.project;
import java.util.List;
public class UpdateProjectRequest {
 private String projectTitle; private String projectDescription; private List<String> skills; private Long projectOwnerId; private String gitHubUrl;
 public String getProjectTitle(){return projectTitle;} public void setProjectTitle(String v){projectTitle=v;}
 public String getProjectDescription(){return projectDescription;} public void setProjectDescription(String v){projectDescription=v;}
 public List<String> getSkills(){return skills;} public void setSkills(List<String> v){skills=v;}
 public Long getProjectOwnerId(){return projectOwnerId;} public void setProjectOwnerId(Long v){projectOwnerId=v;}
 public String getGitHubUrl(){return gitHubUrl;} public void setGitHubUrl(String v){gitHubUrl=v;}
}
