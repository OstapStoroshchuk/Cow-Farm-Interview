import java.util.HashMap;
import java.util.Map;

public class CowFarm {
    private Map<String, Cow> cowIdToCowTable = new HashMap<>();
    private Map<String, String> childCowIdToParentCowIdMap = new HashMap<>();

    public void giveBirth(String parentCowId, String childCowId, String childNickName) {
        cowIdToCowTable.put(childCowId, new Cow(childCowId, childNickName));
        childCowIdToParentCowIdMap.put(childCowId, parentCowId);
    }

    public boolean endLifeSpan(String cowId) {
        if (cowIdToCowTable.remove(cowId) == null) {
            return false;
        }
        return true;
    }

    public void printFarm() {
        System.out.print("Your farm info:\n");
        cowIdToCowTable.forEach((id, cow) -> {
            String parentCowId = childCowIdToParentCowIdMap.get(id);
            System.out.printf("Your nice cow with id [%s] has nickname [%s]. Parent cow id [%s].\n",
                id, cow.getNickname(), parentCowId != null ? parentCowId : "UNKNOWN");
        });
        System.out.println();
    }
}
