public class Student {
    private String Name;
    private int Age;
    private String DateOfBirth;
    private String AlbumNumber;

    public Student(String name, int age, String dateOfBirth, String albumNumber) {
        Name = name;
        Age = age;
        DateOfBirth = dateOfBirth;
        AlbumNumber = albumNumber;
    }

    public String GetName() { return Name; }
    public int GetAge() { return Age; }
    public String GetDateOfBirth() { return DateOfBirth; }
    public String GetAlbumNumber() { return AlbumNumber; }

    public String ToString() {
        return Name + " " + Integer.toString(Age) + " " + DateOfBirth + " " + AlbumNumber;
    }

    public static Student Parse(String str) {
        String[] data = str.split(" ");
        if (data.length != 4)
            return new Student("Brak", 0, "Brak", "Brak");
        return new Student(data[0], Integer.parseInt(data[1]), data[2], data[3]);
    }
}