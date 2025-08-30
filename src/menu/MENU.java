/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package menu;

import java.util.Scanner;

/**
 *
 * @author mayqm
 */
public class MENU {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int opcion;
        String continuar;

        do {
            System.out.println("===== MENÚ PRINCIPAL =====");
            System.out.println("1. Calculadora");
            System.out.println("2. Meses del Año");
            System.out.println("3. Descuento de un producto");
            System.out.println("4. Cálculos de Geometría");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> calculadora(sc);
                case 2 -> mesesDelAnio(sc);
                case 3 -> descuentoProducto(sc);
                case 4 -> calculosGeometricos(sc);
                case 5 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida.");
            }

            if (opcion != 5) {
                System.out.print("¿Desea regresar al menú principal? (si/no): ");
                continuar = sc.next();
            } else {
                continuar = "no";
            }
        } while (continuar.equalsIgnoreCase("si"));

        sc.close();
    }

    // OPCIÓN 1: CALCULADRA
    public static void calculadora(Scanner sc) {
        String continuar;
        do {
            System.out.print("Ingrese la operación (S= Suma, R= Resta, P/M= Multiplicación, D= División): ");
            char op = sc.next().charAt(0);

            System.out.print("Ingrese el primer número: ");
            int a = sc.nextInt();
            System.out.print("Ingrese el segundo número: ");
            int b = sc.nextInt();

            switch (Character.toUpperCase(op)) {
                case 'S' -> System.out.println("Resultado: " + (a + b));
                case 'R' -> System.out.println("Resultado: " + (a - b));
                case 'P', 'M' -> System.out.println("Resultado: " + (a * b));
                case 'D' -> {
                    if (b != 0) {
                        System.out.println("Resultado: " + (a / b));
                    } else {
                        System.out.println("Error: División entre cero.");
                    }
                }
                default -> System.out.println("Operación inválida.");
            }
            System.out.print("¿Desea continuar en la calculadora? (si/no): ");
            continuar = sc.next();
        } while (continuar.equalsIgnoreCase("si"));
    }

    // OPCIÓN 2: MESES DEL AÑO
    public static void mesesDelAnio(Scanner sc) {
        String continuar;
        do {
            System.out.print("Ingrese el número del mes (1-12): ");
            int mes = sc.nextInt();
            System.out.print("Ingrese el año: ");
            int anio = sc.nextInt();

            String nombreMes = "";
            int dias = 0;

            switch (mes) {
                case 1 -> {nombreMes = "Enero"; dias = 31;}
                case 2 -> {
                    nombreMes = "Febrero";
                    if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                        dias = 29;
                    } else {
                        dias = 28;
                    }
                }
                case 3 -> {nombreMes = "Marzo"; dias = 31;}
                case 4 -> {nombreMes = "Abril"; dias = 30;}
                case 5 -> {nombreMes = "Mayo"; dias = 31;}
                case 6 -> {nombreMes = "Junio"; dias = 30;}
                case 7 -> {nombreMes = "Julio"; dias = 31;}
                case 8 -> {nombreMes = "Agosto"; dias = 31;}
                case 9 -> {nombreMes = "Septiembre"; dias = 30;}
                case 10 -> {nombreMes = "Octubre"; dias = 31;}
                case 11 -> {nombreMes = "Noviembre"; dias = 30;}
                case 12 -> {nombreMes = "Diciembre"; dias = 31;}
                default -> {System.out.println("Mes inválido.");}
            }

            if (!nombreMes.equals("")) {
                System.out.println(nombreMes + " tiene " + dias + " días.");
            }

            System.out.print("¿Desea continuar en meses del año? (si/no): ");
            continuar = sc.next();
        } while (continuar.equalsIgnoreCase("si"));
    }

    // OPCIÓN 3: DESCUENTO PRODUCTO
    public static void descuentoProducto(Scanner sc) {
        String continuar;
        do {
            System.out.print("Ingrese el monto de la compra: Q");
            double monto = sc.nextDouble();
            double descuento = 0;

            if (monto < 500) {
                descuento = 0;
            } else if (monto <= 1000) {
                descuento = monto * 0.05;
            } else if (monto <= 7000) {
                descuento = monto * 0.11;
            } else if (monto <= 15000) {
                descuento = monto * 0.18;
            } else {
                descuento = monto * 0.25;
            }

            double precioFinal = monto - descuento;
            System.out.println("Descuento: Q" + descuento);
            System.out.println("Precio final: Q" + precioFinal);

            System.out.print("¿Desea continuar en descuento de producto? (si/no): ");
            continuar = sc.next();
        } while (continuar.equalsIgnoreCase("si"));
    }

    // OPCIÓN 4: CÁLCULOS GEOMÉTRICOS
    public static void calculosGeometricos(Scanner sc) {
        String continuar;
        do {
            System.out.print("Ingrese el nombre de la figura (cuadrado, rectangulo, triangulo): ");
            String figura = sc.next().toLowerCase();

            switch (figura) {
                case "cuadrado" -> {
                    System.out.print("Ingrese el lado del cuadrado: ");
                    double lado = sc.nextDouble();
                    double perimetro = lado * 4;
                    double area = lado * lado;
                    System.out.println("Perímetro: " + perimetro);
                    System.out.println("Área: " + area);
                }
                case "rectangulo" -> {
                    System.out.print("Ingrese la base: ");
                    double base = sc.nextDouble();
                    System.out.print("Ingrese la altura: ");
                    double altura = sc.nextDouble();
                    double perimetro = 2 * (base + altura);
                    double area = base * altura;
                    System.out.println("Perímetro: " + perimetro);
                    System.out.println("Área: " + area);
                }
                case "triangulo" -> {
                    System.out.print("Ingrese la base: ");
                    double base = sc.nextDouble();
                    System.out.print("Ingrese la altura: ");
                    double altura = sc.nextDouble();
                    double area = (base * altura) / 2;
                    System.out.println("Área: " + area);
                }
                default -> System.out.println("Figura inválida.");
            }

            System.out.print("¿Desea continuar en cálculos geométricos? (si/no): ");
            continuar = sc.next();
        } while (continuar.equalsIgnoreCase("si"));
    }
}
    
    

