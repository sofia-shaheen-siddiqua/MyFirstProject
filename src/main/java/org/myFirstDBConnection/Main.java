package org.myFirstDBConnection;

import io.github.cdimascio.dotenv.Dotenv;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.myFirstDBConnection.repo.Student;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Dotenv dotenv = Dotenv.load();

        System.setProperty( "DB_URL",dotenv.get("DB_URL"));
        System.setProperty( "USER", dotenv.get("USER"));
        System.setProperty("PASSWORD",dotenv.get("PASSWORD"));

        SessionFactory sf = new Configuration().configure().buildSessionFactory();

        try( Session session = sf.openSession();){
            Transaction tx = session.beginTransaction();

            Scanner sc = new Scanner(System.in);

            for(int i=1; i<=10; i++){
                System.out.print("Enter name of the Student: " + i);
                String name = sc.nextLine();
                System.out.print("Enter marks secured in Maths by the Student : " + i);
                int math_marks = sc.nextInt();
                System.out.print("Enter marks secured in Science by the Student : " + i);
                int science_marks = sc.nextInt();
                System.out.print("Enter marks secured in Social by the Student : " + i);
                int social_marks = sc.nextInt();

                Student s = new Student(name, math_marks, science_marks, social_marks);
                session.persist(s);
            }
            tx.commit();
            System.out.println("Details of all the students saved successfully");

        }

    }
}

