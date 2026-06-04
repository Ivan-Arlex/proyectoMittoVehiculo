package unipacifico.proyectoMittoVehiculo.mappers;

import unipacifico.proyectoMittoVehiculo.dtos.ProductoDTO;
import unipacifico.proyectoMittoVehiculo.entitys.Producto;

public class ProductoMapper {

    public static ProductoDTO entityToDto(Producto producto){

        return new ProductoDTO(
                producto.getProductoId(),
                producto.getCodigo(),
                producto.getEstado(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getObservacion(),
                producto.getSaldoMinimo(),
                producto.getSaldoMaximo(),
                producto.getTipoProdId(),
                producto.getUdadMedProd(),
                producto.getAlmacenId(),
                producto.getPrecio(),
                producto.getFechaCreacion()
        );
    }

    public static Producto dtoToEntity(ProductoDTO productoDTO){
        return new Producto(
                productoDTO.getTipoProdId(),
                productoDTO.getCodigo(),
                productoDTO.getEstado(),
                productoDTO.getNombre(),
                productoDTO.getDescripcion(),
                productoDTO.getObservacion(),
                productoDTO.getSaldoMinimo(),
                productoDTO.getSaldoMaximo(),
                productoDTO.getTipoProdId(),
                productoDTO.getUdadMedProd(),
                productoDTO.getAlmacenId(),
                productoDTO.getPrecio(),
                productoDTO.getFechaCreacion()
        );
    }
}
