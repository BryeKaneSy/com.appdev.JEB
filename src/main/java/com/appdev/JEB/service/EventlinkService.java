package com.appdev.JEB.service;

import com.appdev.JEB.entity.Eventlink;
import com.appdev.JEB.repository.EventlinkRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventlinkService {

    private final EventlinkRepository repo;

    public EventlinkService(EventlinkRepository repo) {
        this.repo = repo;
    }

    public List<Eventlink> getAll() { return repo.findAll(); }
    public Eventlink getById(Long id) { return repo.findById(id).orElse(null); }
    public Eventlink save(Eventlink e) { return repo.save(e); }
    public void delete(Long id) { repo.deleteById(id); }
}
