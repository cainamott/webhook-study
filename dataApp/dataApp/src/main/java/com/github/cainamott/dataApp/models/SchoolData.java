package com.github.cainamott.dataApp.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class SchoolData {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String schoolName;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "schoolData", cascade = CascadeType.ALL)
    private List<WebhookDetails> webhookDetailsList;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "schoolData", fetch = FetchType.LAZY)
    private List<Student> studentList;
}
