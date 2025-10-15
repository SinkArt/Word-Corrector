package app;

public class Corrector {

    public String handleData(String[] strs) {
        StringBuilder stringBuilder = new StringBuilder();
        int count = 0;

        for (String str : strs) {
            String correctedStr = str;

            if (correctedStr.startsWith("b")) {
                correctedStr = correctedStr.replaceFirst("b", "o");
            }
            if (correctedStr.contains("ibn")) {
                correctedStr = correctedStr.replace("ibn", "ion");
            }
            count++;
            stringBuilder
                    .append(count)
                    .append(") ")
                    .append(correctedStr)
                    .append("\n");
        }
        if (stringBuilder.length() > 0) {
            stringBuilder.setLength(stringBuilder.length() - 1);
        }

        return stringBuilder.toString();
    }
}