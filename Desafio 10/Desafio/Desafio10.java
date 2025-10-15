package desafio10;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class Desafio10 {

    public static void main(String[] args) {
        BigInteger p = new BigInteger("23");
        BigInteger g = new BigInteger("5");

        Person Alice = new Person(p, g);
        Person Bob = new Person(p, g);
        Alice.generateSharedKey(Bob.privateKey);
        Bob.generateSharedKey(Alice.privateKey);

        Scanner sc = new Scanner(System.in);
        System.out.println("Voce eh Alice, e vai mandar uma mensagem para Bob. Digite a mensagem:");
        String msg = sc.nextLine();

        byte[] m = Alice.decrypt(msg);
        System.out.println("Mensagem criptografada: " + Arrays.toString(m));
        System.out.println("Mensagem descriptografada: " + Bob.encrypt(m));

    }

}
