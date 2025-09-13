package com.sks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class OneToOneMain {
	
	public static void main(String[] args) {
		
	    StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();  
	    Metadata meta=new MetadataSources(ssr).getMetadataBuilder().build();  
	      
	    SessionFactory factory=meta.getSessionFactoryBuilder().build();  
	    Session session=factory.openSession();  
	      
	    Transaction t=session.beginTransaction(); 
	    
	    
	    Student s = new Student();
	    s.setName("Karn");
	    s.setAge(25);
	    
	    Address add = new Address();
	    add.setAddLine("Line no 10");
	    add.setCity("New Delhi");
	    add.setCountry("India");
	    
	    Address add1 = new Address();
	    add1.setAddLine("Line no 10");
	    add1.setCity("Mumbai");
	    add1.setCountry("India");
	
	    List<Address> addresses = Arrays.asList(add, add1);
	    s.setAdd(addresses);
	    

	    session.save(s);
	    t.commit();
	    
	    System.out.println("Data persisted successfully.");
	    
	    session.close();
	    factory.close();
	}

}
