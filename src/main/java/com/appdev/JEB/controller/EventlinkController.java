package com.appdev.JEB.controller;

import com.appdev.JEB.entity.Eventlink;
import com.appdev.JEB.service.EventlinkService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/eventlinks")
public class EventlinkController {

    private final EventlinkService service;

    public EventlinkController(EventlinkService service) {
        this.service = service;
    }

    @GetMapping
    public List<Eventlink> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Eventlink getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Eventlink create(@RequestBody Eventlink e) {
        return service.save(e);
    }

    @PutMapping("/{id}")
    public Eventlink update(@PathVariable Long id, @RequestBody Eventlink e) {
        e.setId(id);
        return service.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
