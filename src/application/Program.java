import entities.Champion;

import java.util.Scanner;

public class Program {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        Champion championA, championB;
        String name;
        int initialLife, attack, armor, quantidadeTurnos;

        System.out.println("Digite os dados do primeiro campeão:");
        System.out.print("Nome: ");
        name = sc.nextLine();
        System.out.print("Vida inicial: ");
        initialLife = sc.nextInt();
        System.out.print("Ataque: ");
        attack = sc.nextInt();
        System.out.print("Armadura: ");
        armor = sc.nextInt();
        championA = new Champion(name,initialLife,attack,armor);

        System.out.println();
        System.out.println("Digite os dados do segundo campeão:");
        System.out.print("Nome: ");
        sc.nextLine();
        name = sc.nextLine();
        System.out.print("Vida inicial: ");
        initialLife = sc.nextInt();
        System.out.print("Ataque: ");
        attack = sc.nextInt();
        System.out.print("Armadura: ");
        armor = sc.nextInt();
        championB = new Champion(name,initialLife,attack,armor);

        System.out.println();
        System.out.print("Quantos turnos você deseja executar? ");
        quantidadeTurnos = sc.nextInt();

        for (int turno = 1; turno <= quantidadeTurnos; turno++) {
            championA.takeDamage(championB);
            championB.takeDamage(championA);
            System.out.printf("%nResultado do turno %d: %n", turno);
            System.out.println(championA.status());
            System.out.println(championB.status());

            if (championA.getLife() == 0 || championB.getLife() == 0) {
                break;
            }
        }

        System.out.println();
        System.out.println("FIM DO COMBATE");

        sc.close();
    }
}