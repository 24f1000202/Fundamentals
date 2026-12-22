// these helpers keep plant name cleanup reusable
public class StringHelper {

    // the result trims spaces lowercases everything and capitals only the first letter
    public static String formatName(String rawName) {
        // cleaning first makes the capitalization rule consistent
        String name = rawName.trim().toLowerCase();
        // uppercasing just the first character avoids changing the rest
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    // stringbuilder avoids creating many intermediate strings while joining names
    public static String joinNames(String[] names) {
        // the builder starts empty and receives text in loop order
        StringBuilder result = new StringBuilder();
        for (String name : names) {
            // a separator is needed only after a name has already been added
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append(name);
        }
        // this conversion returns the final result as a normal string
        return result.toString();
    }
}