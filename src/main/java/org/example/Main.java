package org.example;

public class Main {
    public static void main(String[] args){
        ArbolBinarioBusqueda<Integer> arbol = new ArbolBinarioBusqueda<>(Integer::compare);

        insertar(arbol, 10);
        insertar(arbol, 3);
        insertar(arbol, 4);
        insertar(arbol, 56);
        insertar(arbol, 80);
        insertar(arbol, 90);
        insertar(arbol, 56);

    }

    private static void insertar(ArbolBinarioBusqueda<Integer> arbol, int valor){
        if(arbol.insertar(valor))
            System.out.println( valor + " insertado!");
        else
            System.out.println( valor + " No se insertó!");
    }
}