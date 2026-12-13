package id.ahmadpaisal.billionare;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class QuizData {
    public static class Question {
        String question;
        List<String> options;
        int correctIndex;
        String explanation;

        public Question(String q, String[] o, int c, String e) {
            this.question = q;
            this.options = Arrays.asList(o);
            this.correctIndex = c;
            this.explanation = e;
        }
    }

    public static List<Question> getQuestions() {
        List<Question> list = new ArrayList<>();

        // LEVEL 1 - 5 (MUDAH)
        list.add(new Question("Apa nama ibu kota negara Indonesia?", new String[]{"Jakarta", "Bandung", "Surabaya", "Medan"}, 0, "Jakarta adalah ibu kota negara Indonesia."));
        list.add(new Question("Siapa presiden pertama Republik Indonesia?", new String[]{"Soeharto", "B.J. Habibie", "Ir. Soekarno", "Megawati"}, 2, "Ir. Soekarno adalah presiden pertama Indonesia."));
        list.add(new Question("Hewan endemik yang menjadi ikon Nusa Tenggara Timur adalah...", new String[]{"Komodo", "Orangutan", "Harimau Sumatra", "Badak Jawa"}, 0, "Komodo adalah kadal raksasa yang hanya ada di Pulau Komodo, NTT."));
        list.add(new Question("Makanan khas Indonesia yang terbuat dari kedelai dan bertekstur padat adalah...", new String[]{"Tempe", "Tahu", "Oncom", "Kecap"}, 0, "Tempe adalah makanan khas Indonesia yang sangat mendunia."));
        list.add(new Question("Lagu kebangsaan Indonesia adalah...", new String[]{"Garuda Pancasila", "Indonesia Raya", "Tanah Airku", "Rayuan Pulau Kelapa"}, 1, "Lagu Indonesia Raya diciptakan oleh W.R. Supratman."));

        // LEVEL 6 - 10 (SEDANG)
        list.add(new Question("Pulau terbesar di Indonesia adalah...", new String[]{"Pulau Jawa", "Pulau Sumatera", "Pulau Kalimantan", "Pulau Papua"}, 2, "Pulau Kalimantan adalah pulau terbesar di Indonesia."));
        list.add(new Question("Tari Kecak berasal dari provinsi...", new String[]{"Bali", "Jawa Tengah", "Jawa Timur", "Nusa Tenggara Barat"}, 0, "Tari Kecak adalah pertunjukan seni khas dari Bali."));
        list.add(new Question("Candi Borobudur terletak di provinsi...", new String[]{"Jawa Timur", "Jawa Tengah", "Jawa Barat", "DI Yogyakarta"}, 1, "Candi Borobudur terletak di Magelang, Jawa Tengah."));
        list.add(new Question("Alat musik tradisional dari Jawa Barat yang terbuat dari bambu adalah...", new String[]{"Angklung", "Gamelan", "Sasando", "Kolintang"}, 0, "Angklung dimainkan dengan cara digoyangkan."));
        list.add(new Question("Kain tradisional Indonesia yang diakui UNESCO sebagai warisan budaya adalah...", new String[]{"Batik", "Ulos", "Songket", "Tenun Ikat"}, 0, "Batik diakui UNESCO sebagai Warisan Budaya pada 2009."));

        // LEVEL 11 - 15 (SUSAH)
        list.add(new Question("Danau terbesar di Indonesia adalah...", new String[]{"Danau Toba", "Danau Sentani", "Danau Singkarak", "Danau Batur"}, 0, "Danau Toba di Sumatera Utara adalah danau vulkanik terbesar di dunia."));
        list.add(new Question("Selat yang memisahkan Pulau Jawa dan Pulau Sumatera adalah...", new String[]{"Selat Malaka", "Selat Sunda", "Selat Bali", "Selat Karimata"}, 1, "Selat Sunda menghubungkan Laut Jawa dengan Samudra Hindia."));
        list.add(new Question("Pahlawan nasional wanita dari Aceh yang dikenal sebagai 'Cut Nyak' adalah...", new String[]{"Cut Nyak Dhien", "R.A. Kartini", "Dewi Sartika", "Martha Christina Tiahahu"}, 0, "Cut Nyak Dhien adalah pahlawan nasional yang gigih melawan Belanda."));
        list.add(new Question("Ojek online pertama di Indonesia yang menjadi pelopor transportasi daring adalah...", new String[]{"Gojek", "Grab", "Uber", "Maxim"}, 0, "Gojek didirikan pada tahun 2010 dan menjadi decacorn pertama di Indonesia."));
        list.add(new Question("Semboyan negara Indonesia yang tertulis pada pita Burung Garuda adalah...", new String[]{"Tut Wuri Handayani", "Bhinneka Tunggal Ika", "Ing Ngarso Sung Tulodo", "Jalesveva Jayamahe"}, 1, "Bhinneka Tunggal Ika berarti berbeda-beda tetapi tetap satu."));

        // ACAK SOAL BERDASARKAN KATEGORINYA (Mudah, Sedang, Susah)
        Collections.shuffle(list.subList(0, 5));
        Collections.shuffle(list.subList(5, 10));
        Collections.shuffle(list.subList(10, 15));

        return list;
    }
}