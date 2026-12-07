package org.example;

import java.util.Scanner;

public class Main {

    static String[] alumnos;
    static String[] materias;
    static double[][] calificaciones;
    static double[] promedios;

    static int numAlumnos;
    static int numMaterias;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarEncabezado();
        configurarSistema();

        int opcion;
        int opcionSalir = numMaterias + 5;

        do {
            mostrarMenu();
            System.out.print("\nSelecciona una opción: ");
            opcion = leerEntero();

            if (opcion == 1) {
                capturarAlumnos();
            } else if (opcion >= 2 && opcion <= numMaterias + 1) {
                int indiceMateria = opcion - 2;
                capturarCalificaciones(indiceMateria);
            } else if (opcion == numMaterias + 2) {
                mostrarCalificaciones();
            } else if (opcion == numMaterias + 3) {
                mostrarPromedios();
            } else if (opcion == numMaterias + 4) {
                ordenarBurbuja();
            } else if (opcion == opcionSalir) {
                System.out.println("\nSaliendo del sistema...");
            } else {
                System.out.println("\nOpción no válida. Intenta de nuevo.");
            }

        } while (opcion != opcionSalir);

        sc.close();
    }

    public static void mostrarEncabezado() {
        System.out.println("==================================================");
        System.out.println("           TERCER EXAMEN DEPARTAMENTAL            ");
        System.out.println("==================================================");
        System.out.println("Alumno: Osorio Garcia Marco Patricio");
        System.out.println("Boleta: 2026090324");
        System.out.println("Grupo: 3IM10");
        System.out.println("Proyecto: TercerDepartamental");
        System.out.println("==================================================\n");
    }

    public static void configurarSistema() {
        System.out.println("==================================================");
        System.out.println("            CONFIGURACIÓN DEL SISTEMA             ");
        System.out.println("==================================================");

        do {
            System.out.print("Número de alumnos: ");
            numAlumnos = leerEntero();
            if (numAlumnos <= 0) {
                System.out.println("El número de alumnos debe ser mayor que cero.");
            }
        } while (numAlumnos <= 0);

        do {
            System.out.print("Número de materias: ");
            numMaterias = leerEntero();
            if (numMaterias <= 0) {
                System.out.println("El número de materias debe ser mayor que cero.");
            }
        } while (numMaterias <= 0);

        alumnos = new String[numAlumnos];
        materias = new String[numMaterias];
        calificaciones = new double[numAlumnos][numMaterias];
        promedios = new double[numAlumnos];

        for (int i = 0; i < numAlumnos; i++) {
            alumnos[i] = "Sin nombre " + (i + 1);
        }

        System.out.println();
        for (int j = 0; j < numMaterias; j++) {
            System.out.print("Nombre de la materia " + (j + 1) + ": ");
            materias[j] = sc.nextLine();
        }

        System.out.println("\nConfiguración realizada correctamente.");
        System.out.println("==================================================\n");
    }

    public static void mostrarMenu() {
        System.out.println("==================================================");
        System.out.println("             SISTEMA DE CALIFICACIONES            ");
        System.out.println("==================================================");
        System.out.println("1. Capturar alumnos");

        int numOpcion = 2;
        for (int j = 0; j < numMaterias; j++) {
            System.out.println(numOpcion + ". Capturar calificaciones de " + materias[j]);
            numOpcion++;
        }

        System.out.println(numOpcion + ". Mostrar calificaciones");
        numOpcion++;
        System.out.println(numOpcion + ". Mostrar promedios por alumno");
        numOpcion++;
        System.out.println(numOpcion + ". Ordenar alumnos por promedio");
        numOpcion++;
        System.out.println(numOpcion + ". Salir");
        System.out.println("==================================================");
    }

    public static void capturarAlumnos() {
        System.out.println("\n==================================================");
        System.out.println("               CAPTURA DE ALUMNOS                 ");
        System.out.println("==================================================");

        for (int i = 0; i < numAlumnos; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            alumnos[i] = sc.nextLine();
        }

        System.out.println("\nAlumnos registrados correctamente.\n");
    }

    public static void capturarCalificaciones(int indiceMateria) {
        System.out.println("\n==================================================");
        System.out.println("             CAPTURA DE CALIFICACIONES            ");
        System.out.println("               " + materias[indiceMateria].toUpperCase());
        System.out.println("==================================================");

        for (int i = 0; i < numAlumnos; i++) {
            System.out.print("Calificación de " + alumnos[i] + ": ");
            calificaciones[i][indiceMateria] = leerDouble();
        }

        System.out.println("\nCalificaciones registradas correctamente.\n");
    }

    public static void mostrarCalificaciones() {
        System.out.println("\n======================================================================");
        System.out.println("                            CALIFICACIONES                            ");
        System.out.println("======================================================================");

        System.out.print("Alumno\t\t");
        for (int j = 0; j < numMaterias; j++) {
            System.out.print(materias[j] + "\t\t");
        }
        System.out.println();
        System.out.println("----------------------------------------------------------------------");

        for (int i = 0; i < numAlumnos; i++) {
            System.out.print(alumnos[i] + "\t\t");
            for (int j = 0; j < numMaterias; j++) {
                if (calificaciones[i][j] % 1 == 0) {
                    System.out.print((int) calificaciones[i][j] + "\t\t");
                } else {
                    double calRedondeada = Math.round(calificaciones[i][j] * 100.0) / 100.0;
                    System.out.print(calRedondeada + "\t\t");
                }
            }
            System.out.println();
        }
        System.out.println("======================================================================\n");
    }

    public static void calcularPromedios() {
        for (int i = 0; i < numAlumnos; i++) {
            double suma = 0;
            for (int j = 0; j < numMaterias; j++) {
                suma += calificaciones[i][j];
            }
            promedios[i] = suma / numMaterias;
        }
    }

    public static void mostrarPromedios() {
        calcularPromedios();

        System.out.println("\n==================================================");
        System.out.println("               PROMEDIOS POR ALUMNO               ");
        System.out.println("==================================================");
        System.out.println("Alumno\t\t\tPromedio");
        System.out.println("--------------------------------------------------");

        for (int i = 0; i < numAlumnos; i++) {
            double promRedondeado = Math.round(promedios[i] * 100.0) / 100.0;
            System.out.println(alumnos[i] + "\t\t\t" + promRedondeado);
        }
        System.out.println("==================================================\n");
    }

    public static void ordenarBurbuja() {
        calcularPromedios();

        for (int i = 0; i < numAlumnos - 1; i++) {
            for (int j = 0; j < numAlumnos - 1 - i; j++) {
                if (promedios[j] < promedios[j + 1]) {
                    double tempProm = promedios[j];
                    promedios[j] = promedios[j + 1];
                    promedios[j + 1] = tempProm;

                    String tempAlumno = alumnos[j];
                    alumnos[j] = alumnos[j + 1];
                    alumnos[j + 1] = tempAlumno;

                    double[] tempFila = calificaciones[j];
                    calificaciones[j] = calificaciones[j + 1];
                    calificaciones[j + 1] = tempFila;
                }
            }
        }

        System.out.println("\n==================================================================================");
        System.out.println("                          ALUMNOS ORDENADOS POR PROMEDIO                          ");
        System.out.println("==================================================================================");

        System.out.print("Alumno\t\t");
        for (int j = 0; j < numMaterias; j++) {
            System.out.print(materias[j] + "\t\t");
        }
        System.out.println("Promedio");
        System.out.println("----------------------------------------------------------------------------------");

        for (int i = 0; i < numAlumnos; i++) {
            System.out.print(alumnos[i] + "\t\t");
            for (int j = 0; j < numMaterias; j++) {
                if (calificaciones[i][j] % 1 == 0) {
                    System.out.print((int) calificaciones[i][j] + "\t\t");
                } else {
                    double calRedondeada = Math.round(calificaciones[i][j] * 100.0) / 100.0;
                    System.out.print(calRedondeada + "\t\t");
                }
            }
            double promRedondeado = Math.round(promedios[i] * 100.0) / 100.0;
            System.out.println(promRedondeado);
        }
        System.out.println("==================================================================================\n");
    }

    public static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada no válida. Ingresa un número entero: ");
            sc.nextLine();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    public static double leerDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Entrada no válida. Ingresa un número: ");
            sc.nextLine();
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }
}