import java.util.Random;

public enum ResourceEnum {
    GOLD,
    SILVER, 
    COPPER,
    IRON;

    public static ResourceEnum getRandomResource() {
        Random random = new Random();
        return values()[random.nextInt(values().length)];
    }
}