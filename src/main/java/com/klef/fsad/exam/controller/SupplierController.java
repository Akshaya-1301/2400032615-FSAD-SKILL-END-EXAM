package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.entity.Supplier;
import com.klef.fsad.exam.service.SupplierService;

@RestController
@RequestMapping("/supplier")
public class SupplierController {

    @Autowired
    private SupplierService service;

    @PostMapping("/add")
    public Supplier add(@RequestBody Supplier s) {
        return service.addSupplier(s);
    }

    @PutMapping("/update/{id}")
    public Supplier update(@PathVariable int id,
                           @RequestBody Supplier s) {
        return service.updateSupplier(id, s);
    }
}