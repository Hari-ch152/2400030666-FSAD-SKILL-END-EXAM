package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private TicketRepository repo;

    @Autowired
    private EntityManager em;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        Ticket t = new Ticket("Issue Login", new Date(), "Open");
        repo.save(t);

        Query query = em.createQuery(
            "update Ticket set name=?1, status=?2 where id=?3"
        );

        query.setParameter(1, "Updated Issue");
        query.setParameter(2, "Closed");
        query.setParameter(3, 1);

        int rows = query.executeUpdate();

        System.out.println("Rows Updated: " + rows);
    }
}
