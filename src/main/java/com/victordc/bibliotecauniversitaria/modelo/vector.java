/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.bibliotecauniversitaria.modelo;

/**
 *
 * @author Victor Daniel
 */
public class vector {
private int codigo[];
private String libro[];
private String autor[];
private int numpag[];
private int contador;   


public vector(int tamaño){
this.codigo = new int[tamaño];
this.libro = new String[tamaño];
this.autor = new String[tamaño];
this.numpag = new int[tamaño];
this.contador=0;
}

    public int getCodigo(int pos) {
        return codigo[pos];
    }

    public void setCodigo(int pos, int valor) {
        this.codigo[pos] = valor;
    }

    
    public String getLibro(int pos) {
        return libro[pos];
    }

    public void setLibro(int pos, String valor) {
        this.libro[pos] = valor;
    }

    public String getAutor(int pos) {
        return autor[pos];
    }

    public void setAutor(int pos, String valor) {
        this.autor[pos] = valor;
    }

    public int getNumpag(int pos) {
        return numpag[pos];
    }

    public void setNumpag(int pos, int valor) {
        this.numpag[pos] = valor;
    }

public int getContador(){
   return this.contador;
}


public void adicionar(int codigo1, String libro1, String autor1, int numpag1){
  if(contador < codigo.length){
    this.codigo[contador]=codigo1;
    this.libro[contador]=libro1;
    this.autor[contador]=autor1;
    this.numpag[contador]=numpag1;
    contador++;

  }
}
public void intercambiar(int pos1, int pos2){
int tempCodigo = getCodigo(pos1);
setCodigo(pos1, getCodigo(pos2));
setCodigo(pos2, tempCodigo);

String tempLibro = getLibro(pos1);
setLibro(pos1, getLibro(pos2));
setLibro(pos2, tempLibro);

String tempAutor = getAutor(pos1);
setAutor(pos1, getAutor(pos2));
setAutor(pos2, tempAutor);

int tempNumPag = getNumpag(pos1);
setNumpag(pos1, getNumpag(pos2));
setNumpag(pos2, tempNumPag);
}

public boolean compararCodigo(int pos1, int pos2){
return getCodigo(pos1) > getCodigo(pos2);
}

public boolean compararNumPag(int pos1, int pos2){
return getNumpag(pos1) < getNumpag(pos2);
}


public void ordernarCodigo(){
for(int i=0;i<this.contador;i++){
for(int j=i;j<this.contador-1;j++){
if(compararCodigo(i, j+1)){
    intercambiar(i, j+1);
}
}
}
}

public void ordernarNumPag(){
for(int i=0;i<this.contador;i++){
for(int j=i;j<this.contador-1;j++){
if(compararNumPag(i, j+1)){
    intercambiar(i, j+1);
}
  
    
    
    
}
}
}
}



