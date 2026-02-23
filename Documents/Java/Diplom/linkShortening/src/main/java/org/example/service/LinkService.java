package org.example.service;

import org.example.models.Link;
import org.example.repository.LinkRepository;

import java.util.List;

public class LinkService {

    private final LinkRepository repository = new LinkRepository();

    public void addLink(String original, String shortLink) {

        if (original.isBlank() || shortLink.isBlank()) {
            throw new IllegalArgumentException("Fill all fields");
        }

        if (repository.existsByShortLink(shortLink)) {
            throw new IllegalArgumentException("Short link already exists");
        }

        repository.save(original, shortLink);
    }

    public List<Link> getAllLinks() {
        return repository.findAll();
    }

    public void deleteLink(Link link) {
        repository.delete(link.getId());
    }
}
