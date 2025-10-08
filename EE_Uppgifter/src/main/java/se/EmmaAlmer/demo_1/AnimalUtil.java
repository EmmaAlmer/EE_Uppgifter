package se.EmmaAlmer.demo_1;

public class AnimalUtil {

    public AnimalUtil(IAnimal iAnimal) {

        if (iAnimal instanceof IReptile){

            System.out.println("reptil");
        }

        if (iAnimal instanceof IMammal){

            System.out.println("däggdjur");
        }
    }


}
