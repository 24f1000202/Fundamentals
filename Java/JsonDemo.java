public class JsonDemo {

    public static void main(String[] args) {
        String json = createPlantJson("Tulsi", 70);

        System.out.println(json);
        System.out.println("Name: " + readName(json));
    }

    // json is text made of named values inside braces
    private static String createPlantJson(String plantName, int waterLevel) {
        return "{\"name\": \"" + plantName + "\", \"waterLevel\": " + waterLevel + "}";
    }

    // splitting at quotes makes the tulsi name the fourth piece here
    private static String readName(String json) {
        return json.split("\"")[3];
    }
}

/* output
java JsonDemo
{"name": "Tulsi", "waterLevel": 70}
Name: Tulsi
*/