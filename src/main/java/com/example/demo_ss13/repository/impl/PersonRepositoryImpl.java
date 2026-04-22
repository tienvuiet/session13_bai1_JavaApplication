package com.example.demo_ss13.repository.impl;

import com.example.demo_ss13.model.Person;
import com.example.demo_ss13.repository.IPersonRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
@RequiredArgsConstructor
public class PersonRepositoryImpl implements IPersonRepository {
    private final SessionFactory sessionFactory;
    @Override
    public List<Person> getAll() {
         // mo phien thao tac vs database
        Session session = sessionFactory.openSession();
        List<Person> personList = session.createQuery(
                "SELECT p FROM Person p",
                Person.class
                ).list();
        //dong cai session lai
        session.close();
        return personList;
    }

    @Override
    public void save(Person person) {
//        getCurrentSession khac gi so voi opensession
        // persist + merge + remove
        Session session = sessionFactory.openSession();
        // lu du lieu
        session.save(person);
        session.close();
    }
}
