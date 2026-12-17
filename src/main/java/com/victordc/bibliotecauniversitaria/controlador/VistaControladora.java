/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.bibliotecauniversitaria.controlador;
import com.victordc.bibliotecauniversitaria.modelo.vector;
import com.victordc.bibliotecauniversitaria.vista.Vista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.management.StringValueExp;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Victor Daniel
 */
public class VistaControladora implements ActionListener{
    
private vector modelo;
private Vista vista;

public VistaControladora(vector modelo, Vista vista1){
    this.modelo = modelo;
    this.vista = vista1;
    
    this.vista.getBtmAñadirLibro().addActionListener((e)->{
            accionAñadirLibro();
        });
    this.vista.getBtnOrdenarCod().addActionListener((e)->{
            accionOrdenarCodigo();
        });
    this.vista.getBtonOrdenarNumPag().addActionListener((e)->{
            accionOrdenarNumPag();
        });

}
    

public void iniciar(){
    this.vista.setTitle("Biblioteca");
        this.vista.setLocationRelativeTo(null);
        this.vista.setVisible(true);
}


private void accionOrdenarCodigo(){
this.modelo.ordernarCodigo();
accionResultado();
}

private void accionOrdenarNumPag(){

this.modelo.ordernarNumPag();
accionResultado();
}

private void accionAñadirLibro(){
int codi = Integer.parseInt(this.vista.getTxtCodigo().getText());    
int paginas = Integer.parseInt(this.vista.getTxtNumPag().getText());    
String lib = this.vista.getTxtTitulo().getText();
String aut = this.vista.getTxtAutor().getText();

this.modelo.adicionar(codi, lib, aut, paginas);
accionResultado();
limpiar();
}

private void accionResultado(){
    String [] columnas = {"Codigo", "Titulo", "Autor", "Numero de Paginas"};
    DefaultTableModel tabla = new DefaultTableModel(columnas, 0);
    for(int i = 0;i<this.modelo.getContador();i++){
        String cod= String.valueOf(modelo.getCodigo(i));
        String lib= String.valueOf(modelo.getLibro(i));
        String aut= String.valueOf(modelo.getAutor(i));
        String num= String.valueOf(modelo.getNumpag(i));
        
        Object[]fila = {cod, lib, aut, num};
        tabla.addRow(fila);
    }
    
    
    
    this.vista.getTableresult().setModel(tabla);
}

private void limpiar(){
        this.vista.getTxtAutor().setText("");
        this.vista.getTxtCodigo().setText("");
        this.vista.getTxtNumPag().setText("");
        this.vista.getTxtTitulo().setText("");
        
    }
   
 























@Override
    public void actionPerformed(ActionEvent e) {
        
    }
}