import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Trader> traders = new ArrayList<>();
        int i = 0;
        while (i < 1000) {
            traders.add(new Trader("Trader" + i));
            i++;
        }
        World world = new World(traders);
        
        System.out.println("Initial state:");
        world.printTrader();

        

        String input;
        int j = 0;
        do {
            if (j%100==0) {
                world.generateHeatMap();
                HeatMapPanel.showHeatmap(world.generateHeatMap(), world.getTotalResources());
            }
            System.out.println("\nPress 'n' to move traders, 'q' to quit:");
            //input = scanner.nextLine();
            input = "n";
            if (input.equalsIgnoreCase("n")) {
                world.moveTraders();
                System.out.println("\nAfter movement:");
                world.printTrader();
            } else if (input.equalsIgnoreCase("q")) {
                System.out.println("Quitting simulation...");
            } else {
                System.out.println("Invalid input. Please press 'n' or 'q'.");
            }
            j++;
        } while (!input.equalsIgnoreCase("q") && j < 1000);
        
        scanner.close();
    }
}
