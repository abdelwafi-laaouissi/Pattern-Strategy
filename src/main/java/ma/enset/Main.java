package ma.enset;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        Context context = new Context();
        Scanner scanner = new Scanner(System.in);
        Strategy strategy;
        Map<String, Strategy> strategyMap = new HashMap<>();
        while (true) {
            System.out.println("Quelle strategy ?:");
            String str = scanner.nextLine();
            strategy = strategyMap.get(str);
            if (strategy == null) {
                System.out.println("Strategy not found");
                strategy = (Strategy) Class.forName("ma.enset.StrategyImpl"+str).getConstructor().newInstance();
                strategyMap.put(str, strategy);
            }

            context.setStrategy(strategy);
            context.effectuerOperation();
        }
    }
}