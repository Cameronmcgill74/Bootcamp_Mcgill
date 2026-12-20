package com.pluralsight.dealership_api.controllers.controllers;

import com.pluralsight.dealership_api.models.Dealership;
import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.DealershipRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dealerships")
public class DealershipsController {

        private final DealershipRepository dealershipRepository;

        public DealershipsController(DealershipRepository dealershipRepository) {
            this.dealershipRepository = dealershipRepository;
        }
        @GetMapping
        public List<Dealership> getAllDealerships() {
            return dealershipRepository.findAll();
        }
        @GetMapping("/{id}")
    public Dealership getDealershipById(@PathVariable("id") Integer id) {
            return dealershipRepository.findById(id).orElse(null);
        }
    }

