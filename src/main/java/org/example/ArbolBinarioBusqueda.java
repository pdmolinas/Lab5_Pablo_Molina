package org.example;

import java.util.Comparator;
//import java.util.Stack;

public class ArbolBinarioBusqueda<T> {
    private Nodo<T> raiz;
    private final Comparator<T> comparador;

    public ArbolBinarioBusqueda(Comparator<T> comparador){
        this.comparador = comparador;
        this.raiz = null;
    }

    public boolean insertar(T valor){
        Nodo<T> resultado = insertar(valor,raiz);
        if (resultado == null){
            return false;
        }
        raiz = resultado;
        return true;
    }

    private Nodo<T> insertar(T valor, Nodo<T> nodo){
        if(nodo == null){
            nodo = new Nodo<>(valor);
            return nodo;
        }

        if(comparador.compare(valor, nodo.obtenerDato()) == 0){
            return null;
        }

        if(comparador.compare(valor, nodo.obtenerDato()) < 0){
            Nodo<T> aux = insertar(valor, nodo.izquierdo);
            if (aux == null) return null;
            nodo.izquierdo = aux;
            return nodo;
        } else {
            Nodo<T> aux = insertar(valor, nodo.derecho);
            if(aux != null) return null;
            nodo.derecho = aux;
            return  nodo;
        }

    }
}