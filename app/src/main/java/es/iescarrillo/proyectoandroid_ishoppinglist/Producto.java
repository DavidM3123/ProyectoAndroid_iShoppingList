package es.iescarrillo.proyectoandroid_ishoppinglist;

import java.io.Serializable;

public class Producto implements Serializable {

    String id,nombreProducto,notaInformativa,productosFormateados;
    boolean estadoCompra;

    public Producto(){

    }

    public Producto(String id,String nombreProducto,String notaInformativa,boolean estadoCompra){
        this.id=id;
        this.nombreProducto=nombreProducto;
        this.notaInformativa=notaInformativa;
        this.estadoCompra=estadoCompra;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getNotaInformativa() {
        return notaInformativa;
    }

    public void setNotaInformativa(String notaInformativa) {
        this.notaInformativa = notaInformativa;
    }

    public boolean isEstadoCompra() {
        return estadoCompra;
    }

    public void setEstadoCompra(boolean estadoCompra) {
        this.estadoCompra = estadoCompra;
    }

    @Override
    public String toString() {
        productosFormateados=this.nombreProducto;
        return productosFormateados;
    }
}
