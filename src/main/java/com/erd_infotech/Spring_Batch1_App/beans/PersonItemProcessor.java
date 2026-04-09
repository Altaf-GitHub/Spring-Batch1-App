package com.erd_infotech.Spring_Batch1_App.beans;

import com.erd_infotech.Spring_Batch1_App.record.Person;
import org.springframework.batch.item.ItemProcessor;

public class PersonItemProcessor implements ItemProcessor<Person,Person> {


    @Override
    public Person process(Person item) throws Exception {

        String firstName = item.firstName().toUpperCase();
        String lastName = item.lastName().toUpperCase();

         Person transformedPerson  = new Person(firstName, lastName);

        return transformedPerson;
    }
}
