import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;

public class World {
    private List<Trader> traders;
    private Map<Position, Trader> map;
    private Map<Trader, Position> traderPositions;
    private static final int default_width = 100;
    private static final int default_height = 100;
    public static final int aggregation = 5;
    private int totalResources;

    public World(List<Trader> traders) {
        this.traders = traders;
        this.map = new HashMap<>();
        this.traderPositions = new HashMap<>();
        positionTraders();

        for (Trader trader : traders) {
            totalResources += trader.getResources().getTotal();
        }
    }

    public World(List<Trader> traders, Map<Position, Trader> map, Map<Trader, Position> traderPositions) {
        this.traders = traders;
        this.map = map;
        this.traderPositions = traderPositions;

        for (Trader trader : traders) {
            totalResources += trader.getResources().getTotal();
        }
    }

    public void positionTraders() {
        if (traders.size() > (default_height * default_width)/2) {
            throw new IllegalArgumentException("Too many traders for the map size");
        }
        for (Trader trader : traders) {
            boolean traderPlaced = false;
            do {
                Random random = new Random();
                int x = random.nextInt(default_height);
                int y = random.nextInt(default_width);
                Position position = new Position(x, y); 
                if (!map.containsKey(position)) {  
                    map.put(position, trader);
                    traderPositions.put(trader, position);
                    traderPlaced = true;
                }
            } while (!traderPlaced);
        }
    }   

    public void moveTraders() {
        for (Trader trader : traders) {
            boolean inBounds = false;
            Position newPosition = null;
            do {
                Random random = new Random();
                int direction = random.nextInt(4);
                switch (direction) {
                    case 0:
                    if (traderPositions.get(trader).getY() + 1 < default_width) {
                        newPosition = new Position(traderPositions.get(trader).getX(), traderPositions.get(trader).getY() + 1);
                        inBounds = true;
                    }
                    break;
                case 1:
                    if (traderPositions.get(trader).getY() - 1 >= 0) {
                        newPosition = new Position(traderPositions.get(trader).getX(), traderPositions.get(trader).getY() - 1);
                        inBounds = true;
                    }
                    break;
                case 2:
                    if (traderPositions.get(trader).getX() + 1 < default_height) {
                        newPosition = new Position(traderPositions.get(trader).getX() + 1, traderPositions.get(trader).getY());
                        inBounds = true;
                    }
                    break;
                case 3:
                    if (traderPositions.get(trader).getX() - 1 >= 0) {
                        newPosition = new Position(traderPositions.get(trader).getX() - 1, traderPositions.get(trader).getY());
                        inBounds = true;
                    }
                    break;
                }
            } while (!inBounds);

            if (map.containsKey(newPosition)) {
                System.out.println("trade occurred");
                trade(trader, map.get(newPosition));
                Position temp = traderPositions.get(trader);
                traderPositions.put(trader, newPosition);
                traderPositions.put(map.get(newPosition), temp);

                Trader tempTrader = map.get(newPosition);
                map.put(newPosition, trader);
                map.put(temp, tempTrader);
            } else {
                Position temp = traderPositions.get(trader);
                traderPositions.put(trader, newPosition);
                map.remove(temp);
                map.put(newPosition, trader);
            }
        }
    }

    public void trade(Trader trader1, Trader trader2) {
        trader1.trade(trader2);
    }

    public Map<Position, Resources> generateHeatMap() {
        Map<Position, Resources> HeatMap = new HashMap<>();
        Position total = new Position(-1,-1);
        Resources totalResources = new Resources();
        for (Map.Entry<Trader, Position> entry: traderPositions.entrySet()) {
            Resources resources = entry.getKey().getResources();
            Position position = new Position(entry.getValue().getX()/aggregation, entry.getValue().getY()/aggregation);

            if (HeatMap.containsKey(position)) {
                HeatMap.get(position).addResources(resources);
            } else {
                HeatMap.put(position, resources.clone());
            }
            totalResources.addResources(resources);
        }
        HeatMap.put(total, totalResources);
        return HeatMap;
    }
    
    public void printTrader() {
        for (Trader trader : traders) {
            System.out.println(trader.getName() + " is at " + traderPositions.get(trader) + " and has " + trader.getResources().getGold() + " gold, " + trader.getResources().getSilver() + " silver, " + trader.getResources().getCopper() + " copper, and " + trader.getResources().getIron() + " iron.");
        }
    }

    public void printMap() {
        for (Position position : map.keySet()) {
            System.out.println(map.get(position).getName() + " is at " + position);
        }
    }

    public void printTraderPositions() {
        for (Trader trader : traders) {
            System.out.println(trader.getName() + " is at " + traderPositions.get(trader));
        }
    }

    public int getTotalResources() {
        return totalResources;
    }
}
