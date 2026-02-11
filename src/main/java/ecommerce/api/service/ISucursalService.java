package ecommerce.api.service;

import ecommerce.api.dto.SucursalDTO;

import java.util.List;

public interface ISucursalService {
    SucursalDTO crearSucursal(SucursalDTO sucursalDto);
    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto);
    void eliminarSucursal(Long id);
}
