/******************************************************************************

 Online Java Compiler.
 Code, Compile, Run and Debug java program online.
 Write your code in this editor and press "Run" button to execute it.

 *******************************************************************************/
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Long totalGarrafa = sc.nextLong();
        Long taxa = sc.nextLong();

        Long garrafasConsumidas = 0L;
        Long garrafasVazias = 0L;
        Long resto = 0L;

        Long garrafasConsumidasTotal = 0L;

        garrafasVazias = totalGarrafa;
        garrafasConsumidas = garrafasConsumidas + totalGarrafa;

        garrafasConsumidasTotal = retornaNumeroGarrafas(garrafasConsumidas, garrafasVazias, resto, taxa);

        System.out.print(garrafasConsumidasTotal);

    }

    public static Long retornaNumeroGarrafas(Long garrafasConsumidas, Long garrafasVazias, Long resto, Long taxa){
        resto = garrafasVazias % taxa;
        garrafasVazias = garrafasVazias / taxa;
        garrafasConsumidas = garrafasConsumidas + garrafasVazias;
        garrafasVazias += resto;
        if(garrafasVazias > taxa){
            return retornaNumeroGarrafas(garrafasConsumidas, garrafasVazias, resto, taxa);
        } else {
            return garrafasConsumidas;
        }
    }
}