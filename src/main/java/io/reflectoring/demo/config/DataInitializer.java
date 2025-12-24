package io.reflectoring.demo.config;

import io.reflectoring.demo.dao.CustomerRepository;
import io.reflectoring.demo.dao.DivisionRepository;
import io.reflectoring.demo.entities.Customer;
import io.reflectoring.demo.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner loadSampleCustomers(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        return args -> {
            if (customerRepository.count() > 1) {
                return;
            }
            Division division = divisionRepository.findAll().get(0);

            Customer c1 = new Customer(
                    "David", "Smith",
                    "123 Main St", "11111",
                    "5551112222", division
            );

            Customer c2 = new Customer(
                    "Achli", "Altenor",
                    "456 Oak Ave", "22222",
                    "5552223333", division
            );

            Customer c3 = new Customer(
                    "Michael", "Strong",
                    "789 Pine Rd", "33333",
                    "5553334444", division
            );

            Customer c4 = new Customer(
                    "Sarah", "Brown",
                    "321 Elm St", "44444",
                    "5554445555", division
            );

            Customer c5 = new Customer(
                    "Ebony", "Davis",
                    "654 Maple Dr", "55555",
                    "5555556666", division
            );

            customerRepository.save(c1);
            customerRepository.save(c2);
            customerRepository.save(c3);
            customerRepository.save(c4);
            customerRepository.save(c5);
        };
        }
    }
