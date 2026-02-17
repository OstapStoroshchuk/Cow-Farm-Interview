public class CowFarmWithCustomDataStructure {
    private FarmMap<String, Cow> cowIdToCowTable = new FarmMap<>(10);
    private FarmMap<String, String> childCowIdToParentCowIdMap = new FarmMap<>(10);

    public void giveBirth(String parentCowId, String childCowId, String childNickName) {
        cowIdToCowTable.add(childCowId, new Cow(childCowId, childNickName));
        childCowIdToParentCowIdMap.add(childCowId, parentCowId);
    }

    public boolean endLifeSpan(String cowId) {
        return cowIdToCowTable.remove(cowId);
    }

    public void printFarm() {
        cowIdToCowTable.print();
    }
}
