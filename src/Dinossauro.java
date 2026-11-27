
public class Dinossauro {

    private int energia;
    private int velocidade;
    private int temperatura;
    private String humor;

    public Dinossauro() {
        energia = 100;
        velocidade = 50;
        temperatura = 30;
        humor = "feliz";
    }

    public void mostrarStatus() {
        System.out.println("Energia: " + energia);
        System.out.println("Velocidade: " + velocidade);
        System.out.println("Temperatura: " + temperatura);
        System.out.println("Humor: " + humor);
    }

    public int getEnergia() {
        return energia;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public String getHumor() {
        return humor;
    }

    public void pular() {
        if (energia <= 0 || velocidade <= 0) {
            System.out.println("Skeep não consegue pular.");
        } else {
            energia -= 10;
            velocidade -= 10;
            humor = "feliz";

            System.out.println("Skeep pulou!");
            System.out.println("-10 energia");
            System.out.println("-10 velocidade");
        }
    }

    public void correr() {
        if (energia <= 0 || velocidade <= 0) {
            System.out.println("Skeep não consegue correr.");
        } else {
            energia -= 20;
            velocidade -= 10;
            humor = "feliz";

            System.out.println("Skeep correu!");
            System.out.println("-20 energia");
            System.out.println("-10 velocidade");
        }
    }

    public void comer() {
        if (velocidade <= 0) {
            System.out.println("Skeep está muito lento para comer.");
        } else {
            energia += 20;
            velocidade -= 10;
            humor = "feliz";

            System.out.println("Skeep comeu!");
            System.out.println("+20 energia");
            System.out.println("-10 velocidade");
        }
    }

    public void cantar() {
        if (energia <= 0) {
            System.out.println("Skeep está sem energia para cantar.");
        } else {
            energia -= 10;
            humor = "feliz";

            System.out.println("Skeep cantou!");
            System.out.println("-10 energia");
        }
    }

    public void tomarSol() {
        if (temperatura >= 100) {
            System.out.println("Skeep está muito quente e não pode tomar mais sol.");
        } else {
            velocidade += 10;
            temperatura += 10;
            humor = "feliz";

            System.out.println("Skeep tomou sol!");
            System.out.println("+10 velocidade");
            System.out.println("+10 temperatura");
        }
    }

    public void ficarNaSombra() {
        if (temperatura <= 0) {
            System.out.println("Skeep está com frio e não pode ficar na sombra.");
        } else {
            energia += 20;
            temperatura -= 10;
            humor = "triste";

            System.out.println("Skeep ficou na sombra!");
            System.out.println("+20 energia");
            System.out.println("-10 temperatura");
        }
    }

    public void morreu() {
        if (energia <= 0 && velocidade <= 0 && temperatura <= 0) {
            System.out.println("Skeep morreu!");
            System.out.println("Ele ficou sem energia, velocidade e temperatura.");
            System.exit(0);
        } else {
            System.out.println("Skeep ainda está vivo!");
        }
    }
}

