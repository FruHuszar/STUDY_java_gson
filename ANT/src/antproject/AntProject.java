package antproject;

import com.google.gson.Gson;


class Diak {
    private String nev;
    private int kor;

    public Diak(String nev, int kor) {
        this.nev = nev;
        this.kor = kor;
    }

    public String getNev() {
        return nev;
    }

    public int getKor() {
        return kor;
    }

    public void setKor(int kor) {
        this.kor = kor;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }
    
    public void szuletesnap(){
        kor++;
    }

    @Override
    public String toString() {
        return "Ember{nev='" + nev + "', kor=" + kor + "}";
    }
}

public class AntProject {

    public static void main(String[] args) {
        // Feladat: Json formátumú stringből osztály és fordítva
        Gson gson = new Gson();

        // Osztály -> JSON formátumú string
        Diak ember = new Diak("Kis Enciklopédia", 91);
        String jsonSzoveg = gson.toJson(ember);
        System.out.println("JSON string: " + jsonSzoveg);

        // JSON formátumú string -> Osztály
        String bejovoJson = "{\"nev\":\"Nagy Enciklopédia\",\"kor\":71}";
        Diak visszaAlakitottEmber = gson.fromJson(bejovoJson, Diak.class);
        visszaAlakitottEmber.szuletesnap();
        System.out.println("Visszaalakitott objektum: " + visszaAlakitottEmber);
        System.out.println(visszaAlakitottEmber.toString());
    }
    
}
