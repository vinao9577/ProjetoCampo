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
        Scanner leia = new Scanner(System.in);
        int i = 0;
        int op = 0;

        System.out.println("Qual opção você quer jogar: ");
        System.out.println("1- Facil ; 2- Medio ; 3- Dificil");
        op = lerInteiro(1, 3);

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
        if (matriz.length == 9) {
            bombas = 8;
        } else if (matriz.length == 12) {
            bombas = 12;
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
        if (matriz.length == 9) {
            System.out.println("  1  2   3   4   5   6   7   8   9 ");
            for (int i = 0; i < matriz.length; i++) {
                System.out.printf("%2d ", i);
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.printf("[ ]");
                }
                System.out.println("");
            }

        } else if (matriz.length == 12) {
            System.out.println("  1  2   3   4   5   6   7   8   9  10  11  12 ");
            for (int i = 0; i < matriz.length; i++) {
                System.out.printf("%2d ", i);
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.printf("[ ]");
                }
                System.out.println("");
            }

        } else {
            System.out.println("  1  2   3   4   5   6   7   8   9  10  11  12  13  14  15 ");
            for (int i = 0; i < matriz.length; i++) {
                System.out.printf("%2d ", i);
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.printf("[ ]");

                }
                System.out.println("");
            }

        }

        Random rand = new Random();

        for (int cont = 0; cont <= bombas; cont++) {
            int Kaua = rand.nextInt(matriz.length);
            int kaua2 = rand.nextInt(matriz.length);
            matriz[Kaua][kaua2] = 1;
        }
    }
    
    

    public static boolean getJogo(int[][] matriz, int bomba) {
        boolean perdeu = true;
        int cont = 0;
        int pp = 0;
        int col = 0, linha = 0;

        do {
            System.out.println("Escolha a linha");
            linha = lerInteiro(0, matriz.length);

            System.out.println("Escolha a Coluna");
            col = lerInteiro(0, matriz.length);

            if (matriz[linha][col] == 1) {
                System.out.println("Se fudeu ");
                perdeu = false;
                break;
            }

            if (perdeu) {
                System.out.println("Divou");

            }
            cont++;
            pp = matriz.length * matriz.length - bomba;
        } while (cont < pp);

        System.out.println("  1  2   3   4   5   6   7   8   9  10  11  12  13  14  15 ");
        for (int i = 0; i < matriz.length; i++) {
            System.out.printf("%d ", i);
            for (int j = 0; j < matriz[i].length; j++) {
                if (linha == i && col == j) {
                    System.out.printf("[💣]");
                } else {
                    System.out.printf("[ ]");
                }
            }
            System.out.println("");
        }
        return perdeu;
    }

    public static int contB(int[][] matriz,int linha, int col){
        int contB = 0;
      for(int i =0;i<matriz.length;i++){
          for(int j =0;j<matriz[i].length;j++){
              contB += matriz[linha-1][col-1];
              contB += matriz[linha-1][col+1];
              contB += matriz[linha][col-1];
              contB += matriz[linha-1][col+1];
              contB += matriz[linha-1][col];
              contB += matriz[linha-1][col];
              contB += matriz[linha-1][col];
              contB += matriz[linha-1][col];
              contB += matriz[linha-1][col];
              contB += matriz[linha-1][col];
              
              
              
              
              
              
          }
  
      } 
        
        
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
        lematriz(matriz);
        boolean perdeu = getJogo(matriz, bombas);
    }

}
