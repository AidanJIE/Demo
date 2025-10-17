package com.example.demo.controller;

import com.example.demo.dto.UsuarioDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/AidanJIE/api/Usuario")

public class UsuarioController {
    @RequestMapping("/Usuario")
    public ResponseEntity<List<UsuarioDto>>lista(){
        List<UsuarioDto> usuarioDtos = new ArrayList<>();
        for (int i = 0; i < 10; i++)
        {
            usuarioDtos.add(UsuarioDto.builder().user( "Usuario " + i).nombre( "nombre" + i).password("password").build() );
        }
        return ResponseEntity.ok(usuarioDtos);
    }
}
