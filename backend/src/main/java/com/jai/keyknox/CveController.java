package com.jai.keyknox;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cves")
@CrossOrigin(origins = "*")
public class CveController {
    private final CveRepository repo;

    public CveController(CveRepository repo){ this.repo = repo; }

    @GetMapping public List<Cve> all(){ return repo.findAll(); }

    @PostMapping public Cve create(@RequestBody Dtos.CreateCve dto){
        Cve c = new Cve();
        c.setCveId(dto.cveId());
        c.setCvss(dto.cvss());
        c.setDescription(dto.description());
        c.setAffectedProduct(dto.affectedProduct());
        c.setKnownExploited(Boolean.TRUE.equals(dto.knownExploited()));
        return repo.save(c);
    }
}
