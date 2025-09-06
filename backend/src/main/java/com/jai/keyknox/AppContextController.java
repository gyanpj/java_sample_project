package com.jai.keyknox;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/apps")
@CrossOrigin(origins = "*")
public class AppContextController {
    private final ApplicationContextRepository repo;

    public AppContextController(ApplicationContextRepository repo){ this.repo = repo; }

    @GetMapping public List<ApplicationContext> all(){ return repo.findAll(); }

    @PostMapping public ApplicationContext create(@RequestBody Dtos.CreateApp dto){
        ApplicationContext a = new ApplicationContext();
        a.setName(dto.name());
        a.setEnvironment(dto.environment());
        a.setRuntime(dto.runtime());
        a.setRegion(dto.region());
        a.setDatasetSensitivity(dto.datasetSensitivity());
        a.setComponents(dto.components());
        return repo.save(a);
    }
}
