


package com.sistema.facturasc.Servicios;

import org.springframework.stereotype.Service;


import org.springframework.stereotype.Service;

import com.sistema.facturasc.Repositorios.ciudadRepositorio;


import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class CiudadServicio 

{
  private ciudadRepositorio ciudadRepositorios;
  public Ciudad guardarCiudad(Ciudad ciudad) {

  return ciudadRepositorio.save(ciudad);
  }
  public void eliminarCIudad(long id) {
    return ClienteRepositorio.save(cliente);
    private void eliminarCIudad
}
