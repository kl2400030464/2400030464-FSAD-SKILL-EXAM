package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  Configuration cfg = new Configuration();
  cfg.configure();

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Movie m = new Movie();

  m.setId(101);
  m.setName("RRR");
  m.setDate("2022");
  m.setStatus("Released");
  m.setDirector("Rajamouli");
  m.setBudget(500);

  session.save(m);

  System.out.println("Movie Inserted");

  tx.commit();

  session.beginTransaction();

  String hql = "update Movie set name=?1 , status=?2 where id=?3";

  Query q = session.createQuery(hql);

  q.setParameter(1,"RRR Updated");
  q.setParameter(2,"Super Hit");
  q.setParameter(3,101);

  int n = q.executeUpdate();

  System.out.println("Rows Updated: "+n);

  session.getTransaction().commit();

  session.close();
  sf.close();
 }
}