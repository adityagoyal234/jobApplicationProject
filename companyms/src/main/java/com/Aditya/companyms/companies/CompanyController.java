package com.Aditya.companyms.companies;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
public class CompanyController {
    private CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<List<Company>> findAll() {
        return ResponseEntity.ok(companyService.findAll());
    }

    @PostMapping
    public ResponseEntity<String> createCompany(
            @RequestBody Company company) {
        companyService.createCompany(company);
        return new ResponseEntity<>(
                "Company added sucessfully", HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(
            @PathVariable Long id
    ) {
        Company company = companyService.getCompanyById(id);
        if (company != null)
            return new ResponseEntity<>(company, HttpStatus.CREATED);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompanyById(
            @PathVariable Long id
    ) {
        if (companyService.deleteCompanyById(id)) {
            return ResponseEntity.ok(
                    "Company deleted successfully"
            );
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                "Company not found"
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(
            @PathVariable Long id,
            @RequestBody Company updatedCompany
    ) {
        if (companyService.updateCompany(id, updatedCompany)) {
            return ResponseEntity.ok(
                    "Company updated successfully"
            );
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                "Company not found"
        );
    }


}
