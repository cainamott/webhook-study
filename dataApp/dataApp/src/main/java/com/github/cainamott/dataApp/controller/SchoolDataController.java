package com.github.cainamott.dataApp.controller;

import com.github.cainamott.dataApp.models.SchoolData;
import com.github.cainamott.dataApp.models.Student;
import com.github.cainamott.dataApp.models.WebhookDetails;
import com.github.cainamott.dataApp.repository.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/demo")
public class SchoolDataController {

    @Autowired
    private SchoolRepository repository;

    @PostMapping("/addNewSchool")
    public @ResponseBody String addNewSchool(@RequestParam String schoolName){
        SchoolData school =  new SchoolData();
        school.setSchoolName(schoolName);
        repository.save(school);
        return "Saved";
    }

    @PostMapping("/addWebhookEvent/{schoolId}")
    public @ResponseBody String addWebHookEvent(@PathVariable Integer schoolId,
                                                @RequestBody WebhookDetails details){

        Optional<SchoolData> schoolData = repository.findById(schoolId);
        List<WebhookDetails> webhookDetails = new ArrayList<WebhookDetails>();
        WebhookDetails allDetails = new WebhookDetails();
        allDetails.setEventName(details.getEventName());
        allDetails.setSchoolData(schoolData.get());
        allDetails.setEndpointUrl(details.getEndpointUrl());
        webhookDetails.add(allDetails);

        schoolData.get().setWebhookDetailsList(webhookDetails);
        repository.save(schoolData.get());
        return "WebHook Added";
    }

    @PostMapping("/addStudent/{schoolId}")
    public @ResponseBody String addStudent(@PathVariable Integer schoolId,
                                                @RequestBody Student studentData){

        Optional<SchoolData> schoolDataList = repository.findById(schoolId);
        SchoolData schoolData = schoolDataList.get();
        List<Student> students = new ArrayList<Student>();
        Student student = new Student();
        student.setStudentName(studentData.getStudentName());
        student.setAge(studentData.getAge());
        students.add(student);

        schoolData.setStudentList(students);

        repository.save(schoolData);

        WebhookDetails webhookDetails = schoolData
                .getWebhookDetailsList()
                .stream()
                .filter(eventData ->
                    eventData.getEventName().equals("add")).findFirst().orElse(null);

        if(webhookDetails != null && webhookDetails.getEndpointUrl() != null){
            String url = webhookDetails.getEndpointUrl();
            RestTemplate restTemplate = new RestTemplate();
            url += "/" + studentData.getStudentName();
            String result = restTemplate.getForObject(url, String.class);
            System.out.println(result);
        }
        return "Student Added";
    }
}
