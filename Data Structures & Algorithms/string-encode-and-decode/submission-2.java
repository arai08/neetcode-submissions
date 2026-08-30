class Solution {

    public String encode(List<String> strs) {
        
        StringBuilder sb = new StringBuilder();
        for(String str: strs) {
            sb.append(str.length()).append("#").append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {

        List<String> list = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int delimiterPos = str.indexOf("#", i);
            int len = Integer.parseInt(str.substring(i, delimiterPos));
            
            String word = str.substring(delimiterPos + 1, delimiterPos + len + 1);
            list.add(word);
            i = delimiterPos + len + 1;
        }

        return list;
    }
}
