package com.example.demo_ss13.repository;

import com.example.demo_ss13.model.Person;

import java.util.List;

public interface IPersonRepository {
    List<Person> getAll();
    void save(Person person);
}
