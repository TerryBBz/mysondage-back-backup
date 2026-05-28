package com.terrybouleau.mysondage_back.controller;

import com.terrybouleau.mysondage_back.model.Response;
import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.model.User;
import com.terrybouleau.mysondage_back.service.ResponseService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Optional;

@RestController
@RequestMapping("/api/responses")
public class ResponseController {
    private final ResponseService responseService;

    public ResponseController(ResponseService responseService) {
        this.responseService = responseService;
    }

    @GetMapping
    public List<Response> getReponses() {
        return responseService.findAll();
    }

    @GetMapping("/{id}")
    public Response getResponse(@PathVariable Long id) {
        return responseService.findById(id);
    }

   @DeleteMapping("/{id}")
    public void deleteSondage(@PathVariable Long id) {
        responseService.delete(responseService.findById(id));
   }

    @GetMapping("/me/answered")
    public List<Long> getAnsweredSondageIds(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return responseService.findByUser(user).stream()
                .map(r -> r.getSondage().getId())
                .distinct()
                .collect(Collectors.toList());
    }

    @PostMapping
    public void create(@RequestBody Response response, Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        response.setUser(user);
        responseService.create(response);
    }
}
