import java.util.Arrays;

// this demo explains a few common string and array behaviors
public class StringsArraysDemo {

    public static void main(String[] args) {
        // these strings contain inconsistent spaces and letter cases
        String[] plantNames = {"  tulsi", "CACTUS ", "money plant"};

        // cleaning first makes the later string and array operations predictable
        cleanNames(plantNames);
        showStringMethods(plantNames[1]);   // "Money plant" after sorting
        compareStrings(plantNames[0]);
        showArrays();
    }

    // this method normalizes every array entry before sorting it
    private static void cleanNames(String[] names) {
        // the index is needed because each array position is being replaced
        for (int i = 0; i < names.length; i++) {
            names[i] = StringHelper.formatName(names[i]);
        }
        // sorting makes the display result alphabetic
        Arrays.sort(names);
        System.out.println(StringHelper.joinNames(names));
    }

    // these methods inspect text without changing the original string
    private static void showStringMethods(String name) {
        // length counts characters including spaces
        System.out.println("Length: " + name.length());
        // charat uses zero based positions
        System.out.println("First letter: " + name.charAt(0));
        // contains answers only whether the text is found
        System.out.println("Contains 'plant': " + name.contains("plant"));

        // strings are immutable so replace creates a new value
        String changedName = name.replace("plant", "tree");
        System.out.println(name + " -> " + changedName);
    }

    // == compares object identity while equals compares the string content
    private static void compareStrings(String name) {
        // a new string object can contain the same text as the original
        String copy = new String(name);
        System.out.println("== gives " + (name == copy));            // same object?
        System.out.println("equals gives " + name.equals(copy));     // same text?
    }

    // arrays use fixed positions and a 2d array adds another index level
    private static void showArrays() {
        // the fixed size is three and numeric entries start as zero
        int[] waterLevels = new int[3];
        // array indexes select which existing position receives a value
        waterLevels[0] = 70;
        waterLevels[1] = 50;
        System.out.println(Arrays.toString(waterLevels));

        // the first index selects a shelf and the second selects a pot
        String[][] shelves = {{"Tulsi", "Rose"}, {"Cactus"}};
        System.out.println(Arrays.deepToString(shelves));
    }
}
/* output
Cactus, Money plant, Tulsi
Length: 11
First letter: M
Contains 'plant': true
Money plant -> Money tree
== gives false
equals gives true
[70, 50, 0]
[[Tulsi, Rose], [Cactus]]
*/