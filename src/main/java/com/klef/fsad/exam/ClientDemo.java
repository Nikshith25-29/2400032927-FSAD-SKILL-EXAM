package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
   public static void main(String[] args)
   {
      Configuration cfg = new Configuration();
      cfg.configure("hibernate.cfg.xml");

      SessionFactory sf = cfg.buildSessionFactory();
      Session session = sf.openSession();

      Transaction tx = session.beginTransaction();

      // INSERT RECORD
      Vehicle v = new Vehicle();
      v.setName("Car");
      v.setDescription("Four Wheeler");
      v.setDate("2026-03-14");
      v.setStatus("Available");

      session.save(v);

      tx.commit();

      System.out.println("Vehicle Inserted");

      // UPDATE RECORD

      Transaction tx2 = session.beginTransaction();

      Vehicle vehicle = session.get(Vehicle.class,1);
      vehicle.setStatus("Sold");

      session.update(vehicle);

      tx2.commit();

      System.out.println("Vehicle Updated");

      session.close();
      sf.close();
   }
}