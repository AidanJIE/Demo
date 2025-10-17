package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;
import java.util.random.RandomGenerator;
import java.util.Random;

@RestController
@RequestMapping( "/AidanJIE/api")
public class Test
{
    @RequestMapping("/test")
    public ResponseEntity<String> test()
    {
        return ResponseEntity.ok("Ok");
    }

    @RequestMapping("/HolaMundo")
    public ResponseEntity<String> testHolamundo()
    {
        return ResponseEntity.ok("Hola mundo");
    }

    @RequestMapping("/Random")
    public ResponseEntity<String> testRandom()
    {
        Random random = new Random();
        int numeroAleatorio = random.nextInt(100) + 1;
        //System.out.println("El número aleatorio es: " + numeroAleatorio);
        return ResponseEntity.ok("El número es " + numeroAleatorio);
    }

    /* @RequestMapping("/Random")
    public ResponseEntity<String> testRandom()
    {
        Random random = new Random();
        int numeroAleatorio = random.nextInt(100) + 1;
        //System.out.println("El número aleatorio es: " + numeroAleatorio);
        return ResponseEntity.ok("El número es " + numeroAleatorio);
    } */

}
