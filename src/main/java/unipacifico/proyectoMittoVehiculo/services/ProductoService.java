package unipacifico.proyectoMittoVehiculo.services;

import unipacifico.proyectoMittoVehiculo.dtos.ProductoDTO;
import unipacifico.proyectoMittoVehiculo.entitys.Producto;
import java.util.List;

public interface ProductoService {

    Producto saveProducto(Producto producto) throws Exception;

    Producto getProductoById(Long id) throws Exception;

    List<Producto> getAllProductos() throws Exception;

    Producto updateProducto(Producto producto) throws Exception;

    void deleteProducto(Long id) throws Exception;

    byte[] generateProductoReport(List<Producto> productos) throws Exception;

    byte[] generateProductoReportProcedimiento(String codigoProducto) throws Exception;

    void registrarProductoDesdeFormulario(ProductoDTO productoDto) throws Exception;

    byte[] generarExcelProductos() throws Exception;
}