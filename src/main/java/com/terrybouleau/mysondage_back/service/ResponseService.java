package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Response;
import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.model.User;

import java.util.List;

public interface ResponseService {
    void create(Response response);
    void delete(Response response);
    Response findById(Long id);
    List<Response> findAll();
    List<Response> findByUser(User user);
    List<Response> findBySondage(Sondage sondage);
}
