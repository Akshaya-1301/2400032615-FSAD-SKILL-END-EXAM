package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.entity.Supplier;
import com.klef.fsad.exam.repository.SupplierRepository;

import java.util.Optional;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository repo;

    public Supplier addSupplier(Supplier s) {
        return repo.save(s);
    }

    public Supplier updateSupplier(int id, Supplier newData) {
        Optional<Supplier> opt = repo.findById(id);

        if (opt.isPresent()) {
            Supplier s = opt.get();
            s.setName(newData.getName());
            s.setDescription(newData.getDescription());
            s.setDate(newData.getDate());
            s.setStatus(newData.getStatus());
            return repo.save(s);
        }
        throw new RuntimeException("Supplier not found");
    }
}