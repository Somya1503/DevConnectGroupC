package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.PageResponseDTO;
import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.*;
import com.devconnect.DevConnect.repository.*;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service @Transactional
public class DeveloperServiceImpl implements DeveloperService {
 private final DeveloperRepository developers; private final SkillRepository skills;
 public DeveloperServiceImpl(DeveloperRepository developers, SkillRepository skills){this.developers=developers;this.skills=skills;}
 private Pageable pageable(int page,int size,String sort,String order){int p=Math.max(0,page), n=size<1?20:Math.min(size,100); String field=Set.of("name","email","yearsOfExperience","createdAt").contains(sort)?sort:"name"; return PageRequest.of(p,n,Sort.by("desc".equalsIgnoreCase(order)?Sort.Direction.DESC:Sort.Direction.ASC,field));}
 private List<Skill> resolveSkills(List<String> names){ if(names==null)return new ArrayList<>(); List<Skill> result=new ArrayList<>(); for(String raw:names){if(raw==null||raw.isBlank())continue; String name=raw.trim(); Skill sk=skills.findByNameIgnoreCase(name).orElseGet(()->{Skill x=new Skill();x.setName(name);return skills.save(x);}); if(result.stream().noneMatch(x->x.getId().equals(sk.getId())))result.add(sk);} return result; }
 private DeveloperResponseDTO dto(Developer d){return DeveloperResponseDTO.from(d);}
 @Override @Transactional(readOnly=true) public PageResponseDTO<DeveloperResponseDTO> getAllDevelopers(int page,int size,String sort,String order){return PageResponseDTO.of(developers.findAll(pageable(page,size,sort,order)).map(this::dto));}
 @Override @Transactional(readOnly=true) public Optional<DeveloperResponseDTO> getDeveloperById(Long id){return developers.findById(id).map(this::dto);}
 @Override @Transactional(readOnly=true) public PageResponseDTO<DeveloperResponseDTO> getDeveloperBySkill(String skill,int page,int size,String sort,String order){return PageResponseDTO.of(developers.getDeveloperBySkill(skill,pageable(page,size,sort,order)).map(this::dto));}
 @Override public DeveloperResponseDTO createDeveloper(CreateDeveloperRequest r){if(developers.findByEmailOrPhoneNumber(r.getEmail(),r.getPhoneNumber()).isPresent())throw new IllegalArgumentException("Email or phone number already exists"); Developer d=new Developer(); d.setName(r.getName());d.setEmail(r.getEmail());d.setPhoneNumber(r.getPhoneNumber());d.setBio(r.getBio());d.setYearsOfExperience(r.getYearsOfExperience()==null?0.0:r.getYearsOfExperience().doubleValue());d.setGithubInURL(r.getGithubUrl());d.setLinkedInURL(r.getLinkedInUrl());d.setSkills(resolveSkills(r.getSkills()));return dto(developers.save(d));}
 @Override public DeveloperResponseDTO replaceDeveloper(Long id,UpdateDeveloperRequestDTO r){Developer d=developers.findById(id).orElseThrow(()->new ResourceNotFoundException("Developer","id",id)); if(r.getEmail()!=null&&!r.getEmail().equals(d.getEmail())&&developers.findByEmail(r.getEmail()).isPresent())throw new IllegalArgumentException("Email already exists"); d.setName(r.getName());d.setEmail(r.getEmail());d.setPhoneNumber(r.getPhoneNumber());d.setBio(r.getBio());d.setGithubInURL(r.getGithubUrl());d.setLinkedInURL(r.getLinkedInUrl());d.setYearsOfExperience(r.getYearsOfExperience());d.setSkills(resolveSkills(r.getSkills()));return dto(developers.save(d));}
 @Override public Developer updateDeveloper(Long id,Map<String,Object> u){Developer d=developers.findById(id).orElseThrow(()->new ResourceNotFoundException("Developer","id",id)); for(String k:u.keySet()){Object v=u.get(k);switch(k){case "name"->d.setName((String)v);case "email"->{String e=(String)v;if(!Objects.equals(e,d.getEmail())&&developers.findByEmail(e).isPresent())throw new IllegalArgumentException("Email already exists");d.setEmail(e);}case "phoneNumber"->d.setPhoneNumber((String)v);case "bio"->d.setBio((String)v);case "githubUrl"->d.setGithubInURL((String)v);case "linkedInUrl"->d.setLinkedInURL((String)v);case "yearsOfExperience"->d.setYearsOfExperience(v==null?null:((Number)v).doubleValue());case "skills"->{if(v==null)d.setSkills(new ArrayList<>());else if(v instanceof List<?> list)d.setSkills(resolveSkills(list.stream().map(Object::toString).toList()));else throw new IllegalArgumentException("skills must be an array");}default->throw new IllegalArgumentException("Unsupported developer field: "+k);}}return developers.save(d);}
}
