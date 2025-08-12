import java.util.Random;

public class Trader {
    private String name;
    private Resources resources;

    public Trader() {
        this.name = "Trader";
        this.resources = Resources.generateRandomResources();
    }

    public Trader (String name) {
        this.name = name;
        this.resources = Resources.generateRandomResources();
    }

    public String getName() {
        return name;
    }

    public Resources getResources() {
        return resources;
    }

    public void trade(Trader trader) {
        Resources resources1 = this.getResources();
        Resources resources2 = trader.getResources();

        Random random = new Random();
        int randomResource = random.nextInt(4);

        switch (randomResource) {
            case 0:
                resources1.setGold(resources1.getGold() - 1);
                resources2.setGold(resources2.getGold() - 1);

                resources1.setGold(resources1.getGold() + 1);
                resources2.setGold(resources2.getGold() + 1);
                break;
            case 1:
                resources1.setGold(resources1.getGold() - 1);
                resources2.setSilver(resources2.getSilver() - 1);

                resources1.setSilver(resources1.getSilver() + 1);
                resources2.setGold(resources2.getGold() + 1);
                break;
            case 2:
                resources1.setGold(resources1.getGold() - 1);
                resources2.setCopper(resources2.getCopper() - 1);

                resources1.setCopper(resources1.getCopper() + 1);
                resources2.setGold(resources2.getGold() + 1);
                break;
            case 3:
                resources1.setGold(resources1.getGold() - 1);
                resources2.setIron(resources2.getIron() - 1);

                resources1.setIron(resources1.getIron() + 1);
                resources2.setGold(resources2.getGold() + 1);
                break;
        }

    }
}