package Super.URL.controller;

import java.util.Optional;

import Super.URL.model.Link;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
  
import Super.URL.repository.LinkRepository;

@RestController
@RequestMapping("")
public class LinkController {
    private LinkRepository repo;

    LinkController(LinkRepository injectedRepo){
        repo = injectedRepo;
    }

    @GetMapping("/{link}")
    public Optional<Link> getBigLink(@PathVariable String link){
        return repo.findByShortUrl(link);
    }

    @PostMapping("/create")
    public Link createLink(@RequestBody Link link){
        return repo.save(link);
    }
}
