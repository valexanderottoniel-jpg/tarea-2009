/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2009;

import java.util.Scanner;

/**
 *
 * @author valex
 */
public class pruebaparcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opc;
        Scanner lector = new Scanner(System.in);
        do {
            System.out.println("+++++++++++Ccalculadora de matrices+++++++++++");
            System.out.println("1. 2C-5A");
            System.out.println("2. 2A-3B+4C");
            System.out.println("3. 7C-B+2A");
            System.out.println("4. Salir");
            opc = lector.nextInt();
            switch (opc) {
                case 1: {
                    opcion1();
                    System.out.println("opc 1");
                    break;
                }
                case 2: {
                    opcion2();
                    System.out.println("opc 2");
                    break;
                }
                case 3: {
                opcion3();

                    System.out.println("opc 3");
                    break;
                }
                case 4: {
                    break;
                }
                default: {
                    System.out.println("Revise operación");
                }
            }

        } while (opc != 4);
    }

    public static void opcion1() {
        int[][] C = new int[3][2];
        int[][] A = new int[3][2];
        int[][] R = new int[3][2];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese los valres de C");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                C[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = 2 * C[i][j] - 5 * A[i][j];
                System.out.println("|" + R[i][j] + "|");
            }
            System.out.println("");
        }
    }

    public static void opcion2() {
        int[][] C = new int[3][2];
        int[][] A = new int[3][2];
        int[][] B = new int[3][2];
        int[][] R = new int[3][2];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese los valres de C");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                C[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = 2 * A[i][j] - 3 * B[i][j] + 4 * C[i][j];
                System.out.println("|" + R[i][j] + "|");
            }
            System.out.println("");
        }
    }
        public static void opcion3() {
        int[][] C = new int[3][2];
        int[][] A = new int[3][2];
        int[][] B = new int[3][2];
        int[][] R = new int[3][2];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese los valres de C");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                C[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = 7*C[i][j] - B[i][j] + 2*A[i][j];
                System.out.println("|" + R[i][j] + "|");
            }
            System.out.println("");
        }

    }

}

