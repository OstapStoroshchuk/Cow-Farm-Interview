public class Main {
    public static void main(String[] args) {
        CowFarm cowFarm = new CowFarm();
        cowFarm.giveBirth(null, "1", "red cow 1");
        cowFarm.giveBirth("1", "11", "white cow");
        cowFarm.giveBirth("1", "12", "black/white cow");

        cowFarm.printFarm();

        cowFarm.endLifeSpan("11");
        cowFarm.endLifeSpan("12");

        cowFarm.printFarm();

        System.out.println("Custom:\n");

        CowFarmWithCustomDataStructure customCowFarmDataStructure = new CowFarmWithCustomDataStructure();
        customCowFarmDataStructure.giveBirth(null, "1", "red cow 1");
        customCowFarmDataStructure.giveBirth("1", "11", "white cow");
        customCowFarmDataStructure.giveBirth("1", "12", "black/white cow");

        customCowFarmDataStructure.printFarm();

        customCowFarmDataStructure.endLifeSpan("11");
        customCowFarmDataStructure.endLifeSpan("12");

        customCowFarmDataStructure.printFarm();
    }
}
