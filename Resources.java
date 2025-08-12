import java.util.Random;
import java.util.EnumMap;
import java.util.Map;

public class Resources {
    private Map<ResourceEnum, Integer> map;

    public Resources() {
        this.map = new EnumMap<>(ResourceEnum.class);
        this.map.put(ResourceEnum.GOLD, 0);
        this.map.put(ResourceEnum.SILVER, 0);
        this.map.put(ResourceEnum.COPPER, 0);
        this.map.put(ResourceEnum.IRON, 0);
    }

    public Resources(Map<ResourceEnum, Integer> map) {
        this.map = new EnumMap<>(ResourceEnum.class);
        this.map.putAll(map);
    }

    public static Resources generateRandomResources() {
        Map<ResourceEnum, Integer> map = new EnumMap<>(ResourceEnum.class);
        Random random = new Random();
        int gold = random.nextInt(100);
        int silver = random.nextInt(100);
        int copper = random.nextInt(100);
        int iron = random.nextInt(100);
        map.put(ResourceEnum.GOLD, gold);
        map.put(ResourceEnum.SILVER, silver);
        map.put(ResourceEnum.COPPER, copper);
        map.put(ResourceEnum.IRON, iron);
        return new Resources(map);
    }

    public static Resources generate10Resources() {
        Map<ResourceEnum, Integer> map = new EnumMap<>(ResourceEnum.class);
        int gold = 10;
        int silver = 10;
        int copper = 10;
        int iron = 10;
        map.put(ResourceEnum.GOLD, gold);
        map.put(ResourceEnum.SILVER, silver);
        map.put(ResourceEnum.COPPER, copper);
        map.put(ResourceEnum.IRON, iron);
        return new Resources(map);
    }

    public Resources clone() {
        return new Resources(this.map);
    }

    public void addResources(Resources resources) {
        for (ResourceEnum resource : ResourceEnum.values()) {
            this.map.compute(resource, (key, value) -> value + resources.map.get(resource));
        }
    }

    public int getGold() {
        return this.map.get(ResourceEnum.GOLD);
    }

    public int getSilver() {
        return this.map.get(ResourceEnum.SILVER);
    }

    public int getCopper() {
        return this.map.get(ResourceEnum.COPPER);
    }

    public int getIron() {
        return this.map.get(ResourceEnum.IRON);
    }

    public void setGold(int gold) {
        this.map.compute(ResourceEnum.GOLD, (key, value) -> gold);
    }

    public void setSilver(int silver) {
        this.map.compute(ResourceEnum.SILVER, (key, value) -> silver);
    }

    public void setCopper(int copper) {
        this.map.compute(ResourceEnum.COPPER, (key, value) -> copper);
    }

    public void setIron(int iron) {
        this.map.compute(ResourceEnum.IRON, (key, value) -> iron);
    }

    public int getValue(ResourceEnum resource) {
        return this.map.get(resource);
    }

    public int getTotal() {
        return this.map.values().stream().mapToInt(Integer::intValue).sum();
    }
}
