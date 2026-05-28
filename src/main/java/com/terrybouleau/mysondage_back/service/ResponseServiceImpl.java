package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Response;
import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.model.User;
import com.terrybouleau.mysondage_back.repository.ResponseRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResponseServiceImpl implements ResponseService {
    private final ResponseRepository responseRepository;

    public ResponseServiceImpl(ResponseRepository responseRepository) {
        this.responseRepository = responseRepository;
    }

    @Override
    public void create(Response response) {
        responseRepository.save(response);
    }

    @Override
    public void delete(Response response) {
        responseRepository.delete(response);
    }

    @Override
    public Response findById(Long id) {
        return responseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Réponse introuvable (id=" + id + ")"));
    }

    @Override
    public List<Response> findAll() {
        return responseRepository.findAll();
    }

    @Override
    public List<Response> findByUser(User user) {
        return responseRepository.findByUser(user);
    }

    @Override
    public List<Response> findBySondage(Sondage sondage) {
        return responseRepository.findBySondage(sondage);
    }
}
