package com.fachada;

import com.fachada.Models.SistemaCompraFacade;

public class Main {
    public static void main(String[] args) {

        SistemaCompraFacade sistemaCompraFacade = new SistemaCompraFacade();
        sistemaCompraFacade.comprarProducto(" Televisor ", " Carrera 15 # 23 ", " Efectivo ");
        sistemaCompraFacade.comprarProducto(" Nevera ", " Calle 13 # 52 ", " Tarjeta De ");
        sistemaCompraFacade.comprarProducto(" Lavadora ", " Transversal 19 # 26 ", " Efectivo ");
        
        
    }
}