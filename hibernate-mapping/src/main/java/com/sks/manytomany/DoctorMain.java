package com.sks.manytomany;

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
import org.hibernate.query.Query;

public class DoctorMain {
	
	public static void main(String[] args) {
		StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();  
	    Metadata meta = new MetadataSources(ssr).getMetadataBuilder().build();  
	      
	    SessionFactory factory = meta.getSessionFactoryBuilder().build();  
	    Session session = factory.openSession();  
	      
	    Transaction t = session.beginTransaction();
	    
	    Address add1 = new Address();
	    add1.setAddLine("Clinic Add 1");
	    add1.setCity("Kanpur");
	    add1.setCountry("India");
	    
	    Address add2 = new Address();
	    add2.setAddLine("Clinic Add 2");
	    add2.setCity("Mumbai");
	    add2.setCountry("India");
	    
	    List<Address> clinicAddresses = new ArrayList<>();
	    clinicAddresses.add(add1);
	    clinicAddresses.add(add2);
	    
	    Doctor d1 = new Doctor();
	    d1.setName("Dr Bean");
	    d1.setAddresses(clinicAddresses);
	    
	    Doctor d2 = new Doctor();
	    d2.setName("Dr Neha");
	    d2.setAddresses(Arrays.asList(add1));
		
	    session.persist(d1);
	    session.persist(d2);
	    
	    t.commit();
	    
	    
	    String hql = "FROM Doctor where name = 'Dr Neha'";
	    Query<Doctor> query = session.createQuery(hql, Doctor.class);
	    List<Doctor> results = query.list();
	    
	    for(Doctor d : results) {
	    	System.out.println(d);
	    }
	    
	    
	    System.out.println("Data saved successfully.");
	    
	    session.close();
	    factory.close();
		
	}
	
}
