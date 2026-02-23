package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Map;

public class Test {
    static void main(){
        Employee e= new Employee();
        e.setEmpno(10);
        e.setEname("Sree");
        e.setProject(new Project(100,"React"));
        IO.println(e.toString());

        IO.println("---------Using spring-------");
        ApplicationContext ctx = new ClassPathXmlApplicationContext("abc.xml");
        IO.println("-----core container is ready----"+ctx);
        Employee e1 =(Employee)ctx.getBean("r1");
        IO.println(e1.getEname()+"works in the project"+e1.getProject().getProjtech());

        IO.println("---------Using spring with collection-------");
        Manager mm=(Manager)ctx.getBean("m1");
        mm.getSkills().forEach(skills-> IO.println(skills.toUpperCase()));
        mm.getEmails().forEach(emails-> IO.println(emails.toUpperCase()));

        mm.getSalaryDetails().entrySet().forEach(entry->IO.println(entry.getKey()+"  "+entry.getValue()));



    }
}
