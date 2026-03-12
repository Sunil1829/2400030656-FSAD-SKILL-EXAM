package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
public static void main(String args[])
{

Configuration cfg=new Configuration();
cfg.configure("hibernate.cfg.xml");

SessionFactory sf=cfg.buildSessionFactory();
Session session=sf.openSession();

Transaction tx=session.beginTransaction();

Movie m=new Movie();
m.setId(101);
m.setName("Avatar");
m.setDate("2024");
m.setStatus("Released");

session.save(m);

tx.commit();

session.beginTransaction();

Query q=session.createQuery("update Movie set name=?0,status=?1 where id=?2");

q.setParameter(0,"Avatar 2");
q.setParameter(1,"Updated");
q.setParameter(2,101);

q.executeUpdate();

session.getTransaction().commit();

session.close();
sf.close();

System.out.println("Operations completed");

}
}