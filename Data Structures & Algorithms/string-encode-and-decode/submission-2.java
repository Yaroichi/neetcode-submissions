class Solution {

    public String encode(List<String> strs) {
        String sign = ".";
        String initialStr = "";

        for (String s : strs) {
            initialStr += s.length() + sign + s;
        }

        return initialStr;
        
    }

    public List<String> decode(String str) {
        List<String> finalStringList = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int separator = str.indexOf('.', i);
            int length = Integer.parseInt(str.substring(i, separator));
            String substring = str.substring(separator + 1,separator + 1 + length);
            finalStringList.add(substring);
            i = separator + 1 + length;
        }
        return finalStringList;
    }
}
