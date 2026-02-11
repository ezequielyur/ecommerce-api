package ecommerce.api.service;



import ecommerce.api.dto.ProductoDTO;

import java.util.List;

public interface IProductoService {

    ProductoDTO crearProducto(ProductoDTO productoDto);
    ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto);
    void eliminarProducto(Long id);
}
