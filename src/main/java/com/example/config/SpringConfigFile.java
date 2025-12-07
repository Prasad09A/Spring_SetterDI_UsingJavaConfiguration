package com.example.config;

import com.example.ioc.Address;
import com.example.ioc.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfigFile {

    @Bean
    public Address addressObj(){
        Address address = new Address();
        address.setHouseno(104);
        address.setCity("Delhi");
        address.setPincode(431307);

        return address;
    }

    @Bean
    public Student studentObj(){
        Student student= new Student();
        student.setName("Rohit");
        student.setAge(27);
        student.setAddress(addressObj());

        return student;
    }

}
