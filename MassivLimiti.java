package yenipabka;

public class MassivLimiti {

    public static void main(String[] args) {

        try {


            int[] massiv = new int[]{10, 20, 30};
            System.out.println(massiv[5]);
        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Massivdə belə bir indeks yoxdur!");
        }

    }


}
