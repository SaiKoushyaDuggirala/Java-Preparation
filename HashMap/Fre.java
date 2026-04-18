import java.util.LinkedHashMap;
class Fre {
    public static void main(String args[]) {
        LinkedHashMap<Character, Integer> hm = new LinkedHashMap<>();
        String s = "Sai koushya duggirala ";

        for (char c : s.toCharArray()) {
            hm.put(c, hm.getOrDefault(c, 0) + 1);
        }

        for (char c : hm.keySet()) {
            System.out.println(c + " : " + hm.get(c));
        }
    }
}