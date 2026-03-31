package com.sistema.facturasc.Controladores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistema.facturasc.Servicios.CiudadServicio;

import lombok.NoArgsConstructor;

@RestController
@RequestMapping("/api/ciudad")
@NoArgsConstructor
public class CIudadControlador {
    private CiudadServicio ciudadServicio;
    @PostMapping
    public Ciudad guardarCiudad(@RequestBody Ciudad ciudad) {
        return ciudadServicio.guardarCiudad((ciudad));
}
@GetMapping("/{id}")
public  Opcional<Ciudad> void eliminarCIudad@PathVariable Long id )  {
   return ciudadServicio.buscarCiudadPorId(id);
}