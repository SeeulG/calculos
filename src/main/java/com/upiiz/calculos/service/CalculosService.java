package com.upiiz.calculos.service;


import org.springframework.stereotype.Service;

@Service
public class CalculosService {

    public String esPrimo(int n) {
        if (n < 2) return "No es primo";
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return "No es primo";
        }
        return "Es primo";
    }

    public String esPar(int n) {
        return (n % 2 == 0) ? "Es par" : "Es impar";
    }

    public String factorial(int n) {
        if (n < 0) return "No aplica para negativos";
        long resultado = 1;
        for (int i = 2; i <= n; i++) resultado *= i;
        return "Factorial de " + n + " = " + resultado;
    }

    public String sumaPares(int n) {
        long suma = 0;
        for (int i = 2; i <= n; i += 2) suma += i;
        return "Suma de pares entre 1 y " + n + " = " + suma;
    }

    public String sumaImpares(int n) {
        long suma = 0;
        for (int i = 1; i <= n; i += 2) suma += i;
        return "Suma de impares entre 1 y " + n + " = " + suma;
    }
}