package com.romm.siqr.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController @CrossOrigin
@RequestMapping(value="/qr-codes")
public class QRCodeController {
    @GetMapping() // read
    public ResponseEntity<?> findProjectById() {
        return ResponseEntity.ok("olá");
    }
}
