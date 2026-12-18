class ReverseString {

    String reverse(String inputString) {
        char[] asArray = inputString.toCharArray();
        StringBuilder result = new StringBuilder();
        int lengthOf = inputString.length();
        for (int index = lengthOf - 1; index > -1; index--) {
            result.append(asArray[index]);
        }
        return result.toString();
    }
}