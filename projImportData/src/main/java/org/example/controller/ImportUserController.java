package org.example.controller;

import org.example.model.ImportUser;
import org.example.service.ImportUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/importUser")
public class ImportUserController {

    @Autowired
    private ImportUserService service;

    @PostMapping
    public Object importar(@RequestBody ImportUser dto) {
        return service.processarImportacao(dto);
    }
}