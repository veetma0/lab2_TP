package javaapplication1;

import entity.Plan;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.util.List;

public class TestPlan {
    public static void main(String[] args) {
        SessionFactory sf = NewHibernateUtil.getSessionFactory();
        Session session = null;
        Transaction tx = null;

        try {
            session = sf.openSession();
            tx = session.beginTransaction();

            // Чтение всех записей из таблицы plan - устаревший метод
            List<Plan> plans = session.createQuery("from Plan").list();

            System.out.println("=== Список планов ===");
            for (Plan p : plans) {
                System.out.println(p.getKod() + " - " +
                        p.getSpeciality() + " - " +
                        p.getData());
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }

        sf.close();
    }
}