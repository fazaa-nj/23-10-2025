public class arrayPelajaran {
    public static void main(String[] args) {
        String mapel[] = {"Matematika", "PJOK", "Produktif", "Bahasa Indonesia", "Sejarah", "Seni Budaya"};

        System.out.println("List mata pelajaran");
        for (int i = 0; i < mapel.length; i++) {
            System.out.println(i + 1 + "." + mapel[i]);
            
        }
    }
    
}
