package com.re.repository;

import com.re.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines() {
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT m FROM Medicine m WHERE m.expiryDate < :currentDate";
            return session.createQuery(hql, Medicine.class)
                    .setParameter("currentDate", LocalDate.now())
                    .getResultList();
        }
    }
}
