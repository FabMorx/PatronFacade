package com.fachada.Models;

public class SistemaCompraFacade {
    private Envio envio;
    private Inventario inventario;
    private Pago pago;

    public SistemaCompraFacade() {
        this.envio =  new Envio();
        this.inventario =  new  Inventario();
        this.pago = new Pago();
    }
    public void comprarProducto(String producto, String direccion , String metodoPago){
        inventario.verificarDisponibilidad(producto);
        envio.gestionarEnvio(direccion);
        pago.procesarPago(metodoPago);
        System.out.println("Compra realizada Exitosamente...");  
    }


}
