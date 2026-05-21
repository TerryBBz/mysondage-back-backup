package com.terrybouleau.mysondage_back.repository;

import com.terrybouleau.mysondage_back.model.Response;
import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResponseRepository extends JpaRepository<Response, Long> {
    List<Response> findByUser(User user);

    List<Response> findBySondage(Sondage sondage);
}
