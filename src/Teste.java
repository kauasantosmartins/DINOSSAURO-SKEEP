 
import java.util.Scanner; 
 
public class Teste { 
    public static void main(String[] args) { 
        Dinossauro skeep = new Dinossauro(); 
        Scanner scan = new Scanner(System.in); 
 
        while (true) { 
            //Status do Skeep 
            System.out.println(); 
            skeep.mostrarStatus(); 
            System.out.println(); 
 
            //Menu 
            System.out.println("---SKEEP TAMAGOCHI---\n - P: pular\n - C: correr\n - M: comer\n - S: tomar sol\n - A: cantar\n - O: ficar na sombra\n - X: sair): "); 
 
            String textoMaiusculo = scan.nextLine().toUpperCase(); 
            char letra = textoMaiusculo.charAt(0); 
             
            switch (letra) { 
                case 'P': 
                    skeep.pular();     
                    break; 
                case 'C': 
                    skeep.correr();     
                    break; 
                case 'M': 
                    skeep.comer();     
                    break; 
                    case 'S': 
                        skeep.tomarSol();     
                        break; 
                case 'A': 
                    skeep.cantar();     
                    break; 
                case 'O': 
                    skeep.ficarNaSombra();     
                    break; 
                case 'X': 
                    System.out.println("Desligando programa..."); 
                    scan.close(); 
                    return; 
                default: 
                    System.out.println("Opção inválida. Digite novamente."); 
                    break;  
            } 
 
            skeep.morreu(); 
        } 
    } 
} 
