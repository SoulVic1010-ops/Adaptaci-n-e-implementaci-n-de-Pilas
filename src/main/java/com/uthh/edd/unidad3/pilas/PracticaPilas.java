/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uthh.edd.unidad3.pilas;

/**
 * 
 * @author Victo
 */
public class PracticaPilas {

    private static int prueba = 0;

    static void mostrarEstado(String titulo, Pila<?> pila) {
        prueba++;
        System.out.println("\n Prueba " + prueba + ": " + titulo);
        pila.mostrar();
        System.out.println("    Tamanio: " + pila.getTamanio()
                + " | Vacia: " + pila.estaVacia());
    }

    static void seccion(String nombre) {
        System.out.println("  " + nombre);
    }

    static String invertirCadena(String texto) {
        Pila<Character> pilaLetras = new Pila<>();
        for (int i = 0; i < texto.length(); i++) {
            pilaLetras.push(texto.charAt(i));
        }
        StringBuilder invertida = new StringBuilder();
        while (!pilaLetras.estaVacia()) {
            invertida.append(pilaLetras.pop());
        }
        return invertida.toString();
    }

    public static void main(String[] args) {

        System.out.println("PRACTICA: PILAS (LIFO) EN JAVA");

        seccion("1. Crear pila y verificar estado vacio");
        Pila<Integer> pila = new Pila<>();
        mostrarEstado("Pila nueva", pila);

        seccion("2. push(valor) - apilar elementos");
        pila.push(10);
        mostrarEstado("push(10)", pila);
        pila.push(20);
        mostrarEstado("push(20)", pila);
        pila.push(30);
        mostrarEstado("push(30)", pila);
        pila.push(40);
        mostrarEstado("push(40)", pila);

        seccion("3. peek() - consultar la cima sin eliminar");
        System.out.println("    peek() = " + pila.peek());
        mostrarEstado("Despues de peek() (la pila no cambia)", pila);

        seccion("4. pop() - desapilar (orden LIFO)");
        System.out.println("    pop() = " + pila.pop() + "  (ultimo en entrar)");
        mostrarEstado("Despues del primer pop()", pila);
        System.out.println("    pop() = " + pila.pop());
        mostrarEstado("Despues del segundo pop()", pila);
        System.out.println("    Nueva cima con peek() = " + pila.peek());

        seccion("5. Vaciar la pila con pop() hasta que este vacia");
        while (!pila.estaVacia()) {
            System.out.println("    pop() = " + pila.pop());
        }
        mostrarEstado("Pila despues de desapilar todo", pila);

        seccion("6. Manejo de excepciones (pila vacia)");
        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println("    Error controlado en pop():  " + e.getMessage());
        }
        try {
            pila.peek();
        } catch (IllegalStateException e) {
            System.out.println("    Error controlado en peek(): " + e.getMessage());
        }

        seccion("7. Pila generica con String y metodo vaciar()");
        Pila<String> pilaTextos = new Pila<>();
        pilaTextos.push("Lunes");
        pilaTextos.push("Martes");
        pilaTextos.push("Miercoles");
        mostrarEstado("Pila de String", pilaTextos);
        pilaTextos.vaciar();
        mostrarEstado("Despues de vaciar()", pilaTextos);

        seccion("8. Aplicacion: invertir una cadena con LIFO");
        String palabra = "ESTRUCTURA";
        System.out.println("    Original:  " + palabra);
        System.out.println("    Invertida: " + invertirCadena(palabra));

        System.out.println("\n FIN DE LAS PRUEBAS");
    }
}
