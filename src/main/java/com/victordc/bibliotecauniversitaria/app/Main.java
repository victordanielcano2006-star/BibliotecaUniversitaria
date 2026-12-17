/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.victordc.bibliotecauniversitaria.app;

import com.victordc.bibliotecauniversitaria.controlador.VistaControladora;
import com.victordc.bibliotecauniversitaria.modelo.vector;
import com.victordc.bibliotecauniversitaria.vista.Vista;

/**
 *
 * @author Victor Daniel
 */
public class Main {

    public static void main(String[] args) {
     vector modelo = new vector(10);
     Vista vista1 = new Vista();
     VistaControladora controlador = new VistaControladora(modelo, vista1);
     controlador.iniciar();
    }
}
