import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StringExample {

    public static void main(String[] args) {

        // ===================STRING===============================

        String detail = "rajamanickam from karur, banu from chennai";
        Integer length = detail.length(); // 42
        char[] chars = detail.toCharArray(); // ['r', 'a', 'j', 'a', 'etc']
        String charsToString = String.copyValueOf(chars); // rajamanickam from karur, banu from chennai
        String charsToSubString = String.copyValueOf(chars, 0, 10); // rajamanik
        String cleanV1 = detail.trim(); // remove starting & tailing space
        String cleanV2 = detail.strip(); // remove starting & tailing space by uniocde
        String cleanV3 = detail.stripLeading(); // remove only starting space
        String cleanV4 = detail.stripTrailing(); // remove only ending space
        String cleanV5 = detail.stripIndent(); // remove unwanted line space & keep intent (for code slignment)
        IntStream intStream = detail.chars(); // assci stream [101, 97, 100, 97 etc]
        List<Character> users = detail.chars().mapToObj(c -> (char) c).toList(); // ['r', 'a', 'j', etc]
        String upper = detail.toUpperCase(); // RAJAMANICKAM FROM KARUR
        String lower = detail.toLowerCase(); // rajamanickam from karur
        String[] words = detail.split(" "); // ["rajamanickam", "from", "karur", "banu", etc]
        String replaced = detail.replace("karur", "chennai"); // rajamanickam from chennai
        String replaceAll = detail.replaceAll("from", "is in "); // from => is in
        Character character = detail.charAt(10); // a
        Integer index = detail.indexOf("am"); // 3
        Integer lastIndex = detail.lastIndexOf("am"); // 10
        String subStringV1 = detail.substring(35); // chennai
        String subStringV2 = detail.substring(25, 35); // banu from
        String numberString = String.valueOf(0); // "0"
        String format = String.format("Hello %s", "world"); // Hello World
        Boolean equal = "raja".equals("raja"); // true
        Boolean equal2 = "raja" == "raja"; // true;
        Boolean equal3 = "raja" == new String("raja"); // false
        String str = "raja".toString(); // raja
        Boolean startWith = str.startsWith("ra");
        Boolean endWith = str.endsWith("ja");
        Boolean contains = detail.contains("raja");
        String s1 = new String("java");
        String s2 = "java";
        String s3 = s1.intern(); // Moves a string to the String Constant Pool (SCP)
        System.out.println(s1 == s2); // false
        System.out.println(s2 == s3); // true
        String repeated = "Hi".repeat(5); // "HiHiHiHiHi"
        String text = "Java\nSpring\nMySQL";
        Stream<String> lines = text.lines();
        // lines.forEach(System.out::println);
        "12345".matches("\\d+"); // true

        // ==================STRING BUILDER=====================
        StringBuilder sb = new StringBuilder(detail); // String to StringBuilder
        String string = sb.toString(); // StringBuilder to String
        sb.reverse().reverse().toString(); // iannehc morf unab ,rurak morf makcinamajar
        sb.substring(10); // am from karur, banu from chennai
        sb.substring(10, 35); // am from karur, banu from 
        sb.charAt(0); // r
        sb.setCharAt(0, 'k'); // kajamanickam
        sb.indexOf("am"); // 3
        sb.lastIndexOf("am"); // 10
        sb.delete(40, 42); // kajamanickam from karur, banu from chenn
        sb.deleteCharAt(39); // kajamanickam from karur, banu from chen
        sb.replace(35, 38, "kkkkss"); // kajamanickam from karur, banu from kkkkssn
        sb.insert(40, "_r_");
        sb.append(0.0);
        // sb.setLength(4); // kaja
        System.out.println(sb.toString());


    }
}
