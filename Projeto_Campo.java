package aula.pkg11;

import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public class Projeto_Campo {

    public static boolean estaVazio(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) != ' ') {
                return false;
            }
        }
        return true;
    }

    public static String removerEspacos(String texto) {
        int inicio = 0;
        int fim = texto.length() - 1;

        while (inicio <= fim && texto.charAt(inicio) == ' ') {
            inicio++;
        }
        while (fim >= inicio && texto.charAt(fim) == ' ') {
            fim--;
        }

        if (inicio > fim) {
            return "";
        }

        return texto.substring(inicio, fim + 1);
    }

    public static boolean soDigitos(String texto) {
        if (texto.length() == 0) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            boolean digito = texto.charAt(i) >= '0' && texto.charAt(i) <= '9';
            if (!digito) {
                return false;
            }
        }
        return true;
    }

    public static int lerInteiro(int min, int max) {
        Scanner leia = new Scanner(System.in);
        int valor = 0;
        boolean entradaValida = false;

        while (!entradaValida) {
            String entrada = removerEspacos(leia.nextLine());

            if (estaVazio(entrada)) {
                System.out.print("  Entrada vazia! Digite entre " + min + " e " + max + ": ");
                continue;
            }

            if (!soDigitos(entrada)) {
                System.out.print("  Apenas numeros! Entre " + min + " e " + max + ": ");
                continue;
            }

            valor = 0;
            for (int i = 0; i < entrada.length(); i++) {
                valor = valor * 10 + (entrada.charAt(i) - '0');
            }

            boolean dentroDoIntervalo = valor >= min && valor <= max;
            if (dentroDoIntervalo) {
                entradaValida = true;
            } else {
                System.out.print("  Invalido! Digite entre " + min + " e " + max + ": ");
            }
        }

        return valor;
    }

    public static int[][] getamanhos() {
        int i = 0;

        System.out.println("Qual opção você quer jogar: ");
        System.out.println("1- Facil ; 2- Medio ; 3- Dificil");
        int op = lerInteiro(1, 3);

        if (op == 1) {
            i = 6;
        } else if (op == 2) {
            i = 9;
        } else {
            i = 12;
        }

        int[][] matriz = new int[i][i];
        return matriz;
    }

    public static int Getbomba(int[][] matriz) {
        int bombas = 0;

        if (matriz.length == 6) {
            bombas = 8;
        } else if (matriz.length == 9) {
            bombas = 16;
        } else {
            bombas = 22;
        }

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = 0;
            }
        }

        return bombas;
    }

    public static void inicioJogo(int[][] matriz, int bombas) {

        System.out.printf("  ");
        for (int i = 0; i < matriz.length; i++) {
            System.out.printf(" %2d", i);
        }
        System.out.println("");
        for (int i = 0; i < matriz.length; i++) {
            System.out.printf("%2d ", i);
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("[ ]");
            }
            System.out.println("");

        }

        Random rand = new Random();

        for (int cont = 0; cont < bombas; cont++) {
            int lin = rand.nextInt(matriz.length);
            int col = rand.nextInt(matriz.length);
            matriz[lin][col] = 1;
        }
    }

    public static boolean getJogo(int[][] matriz, int bomba) {
        boolean perdeu = true;
        int cont = 0;
        int col = 0, linha = 0;
        boolean[][] aberto = new boolean[matriz.length][matriz.length];
        int pp = matriz.length * matriz.length - bomba;

        do {

            System.out.println("Escolha a linha (0 a " + (matriz.length - 1) + ")");
            linha = lerInteiro(0, matriz.length - 1);

            System.out.println("Escolha a Coluna (0 a " + (matriz.length - 1) + ")");
            col = lerInteiro(0, matriz.length - 1);

            while (aberto[linha][col]) {

                System.out.println("Faz de novo arrombado ja marcou essa");

                System.out.println("Escolha a linha (0 a " + (matriz.length - 1) + ")");
                linha = lerInteiro(0, matriz.length - 1);

                System.out.println("Escolha a Coluna (0 a " + (matriz.length - 1) + ")");
                col = lerInteiro(0, matriz.length - 1);

            }

            if (matriz[linha][col] == 1) {
                System.out.println("Se fudeu");
                perdeu = false;
                break;
            } else {
                aberto[linha][col] = true;

                System.out.printf("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");

                System.out.printf("  ");
                for (int i = 0; i < matriz.length; i++) {
                    System.out.printf(" %3d", i);
                }
                System.out.println("");
                for (int i = 0; i < matriz.length; i++) {
                    System.out.printf("%2d ", i);
                    for (int j = 0; j < matriz[i].length; j++) {
                        if (aberto[i][j]) {
                            System.out.printf("[%2d]", contB(matriz, i, j));
                        } else {
                            System.out.printf("[  ]");
                        }
                    }
                    System.out.println();
                }
                                    System.out.printf("\n\n\n\n");

                cont++;
            }

            if (cont >= pp) {
                System.out.println("Divou!");
                break;
            }

        } while (cont < pp);

        System.out.println("\nJogo:");
        System.out.print("   ");
        for (int j = 0; j < matriz.length; j++) {
            System.out.printf("%2d ", j);
        }
        System.out.println();

        for (int i = 0; i < matriz.length; i++) {
            System.out.printf("%2d ", i);
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 1) {
                    System.out.printf("[💣]");
                } else {
                    System.out.printf("[ ]");
                }
            }
            System.out.println();
        }

        return perdeu;
    }

    public static int contB(int[][] matriz, int linha, int col) {
        int contB = 0;
        int maxL = matriz.length - 1;
        int maxC = matriz[0].length - 1;

        // canto superior esquerdo
        if (linha == 0 && col == 0) {
            contB += matriz[0][1];
            contB += matriz[1][0];
            contB += matriz[1][1];

            // canto superior direito
        } else if (linha == 0 && col == maxC) {
            contB += matriz[0][maxC - 1];
            contB += matriz[1][maxC];
            contB += matriz[1][maxC - 1];

            // canto inferior esquerdo
        } else if (linha == maxL && col == 0) {
            contB += matriz[maxL][1];
            contB += matriz[maxL - 1][0];
            contB += matriz[maxL - 1][1];

            // canto inferior direito
        } else if (linha == maxL && col == maxC) {
            contB += matriz[maxL][maxC - 1];
            contB += matriz[maxL - 1][maxC];
            contB += matriz[maxL - 1][maxC - 1];

            // borda de cima
        } else if (linha == 0) {
            contB += matriz[0][col - 1];
            contB += matriz[0][col + 1];
            contB += matriz[1][col - 1];
            contB += matriz[1][col];
            contB += matriz[1][col + 1];

            // borda de baixo
        } else if (linha == maxL) {
            contB += matriz[maxL][col - 1];
            contB += matriz[maxL][col + 1];
            contB += matriz[maxL - 1][col - 1];
            contB += matriz[maxL - 1][col];
            contB += matriz[maxL - 1][col + 1];

            // borda esquerda
        } else if (col == 0) {
            contB += matriz[linha - 1][0];
            contB += matriz[linha + 1][0];
            contB += matriz[linha - 1][1];
            contB += matriz[linha][1];
            contB += matriz[linha + 1][1];

            // borda direita
        } else if (col == maxC) {
            contB += matriz[linha - 1][maxC];
            contB += matriz[linha + 1][maxC];
            contB += matriz[linha - 1][maxC - 1];
            contB += matriz[linha][maxC - 1];
            contB += matriz[linha + 1][maxC - 1];

            // centro (caso geral)
        } else {
            contB += matriz[linha - 1][col + 1];
            contB += matriz[linha - 1][col];
            contB += matriz[linha - 1][col - 1];
            contB += matriz[linha + 1][col + 1];
            contB += matriz[linha + 1][col];
            contB += matriz[linha + 1][col - 1];
            contB += matriz[linha][col + 1];
            contB += matriz[linha][col - 1];
        }

        return contB;
    }

    public static void lematriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf(" [%2d][%d]: %d", i, j, matriz[i][j]);
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));
        int[][] matriz = getamanhos();
        int bombas = Getbomba(matriz);
        inicioJogo(matriz, bombas);
        boolean perdeu = getJogo(matriz, bombas);
    }
}
