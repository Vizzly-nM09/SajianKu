package com.example.aplikasifoodgallery.data;

import com.example.aplikasifoodgallery.R;
import com.example.aplikasifoodgallery.model.Recipe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Penyedia koleksi resep makanan lokal untuk komunitas kuliner SajianKu.
 */
public final class RecipeRepository {

    public static final String CATEGORY_NUSANTARA = "Nusantara";
    public static final String CATEGORY_SARAPAN = "Sarapan";
    public static final String CATEGORY_INTERNASIONAL = "Internasional";

    private RecipeRepository() {
    }

    public static List<Recipe> getRecipes() {
        List<Recipe> recipes = new ArrayList<>();

        recipes.add(new Recipe(
                1,
                "Nasi Goreng Kampung",
                "Raka Pratama",
                CATEGORY_NUSANTARA,
                "20 mnt",
                "Mudah",
                R.drawable.img_nasi_goreng,
                180,
                "Nasi goreng rumahan beraroma rempah kunyit, bawang putih, dan irisan paprika merah yang gurih hangat.",
                Arrays.asList(
                        "2 piring nasi putih dingin (usahakan tidak lembek)",
                        "150 gr daging ayam potong dadu kecil",
                        "5 butir bawang merah dan 3 siung bawang putih, haluskan",
                        "1/2 buah paprika merah dan 1/2 bawang bombai, iris memanjang",
                        "1/2 sdt kunyit bubuk dan 1 sdm saus tiram",
                        "1 batang daun bawang, iris tipis",
                        "Garam, merica, dan minyak goreng secukupnya"
                ),
                Arrays.asList(
                        "Panaskan 2 sdm minyak goreng di wajan dengan api sedang, lalu tumis bumbu halus dan irisan bawang bombai hingga harum.",
                        "Masukkan potongan daging ayam dan aduk hingga berubah warna serta matang merata.",
                        "Tambahkan irisan paprika merah, nasi putih dingin, dan kunyit bubuk, lalu besarkan api sambil diaduk cepat.",
                        "Tuangkan saus tiram, garam, dan merica, lalu aduk hingga seluruh bumbu melapisi butiran nasi.",
                        "Masukkan irisan daun bawang, aduk sebentar, lalu sajikan selagi hangat."
                )
        ));

        recipes.add(new Recipe(
                2,
                "Hawaiian Chicken Pizza",
                "Nadia Kusuma",
                CATEGORY_INTERNASIONAL,
                "45 mnt",
                "Sedang",
                R.drawable.img_hawaiian_pizza,
                225,
                "Pizza panggang bertekstur lembut renyah dengan saus tomat basil, daging asap gurih, irisan nanas manis, dan keju mozzarella leleh.",
                Arrays.asList(
                        "1 lembar adonan roti pizza siap panggang",
                        "150 gr daging ayam asap atau dada ayam panggang, iris tipis",
                        "4 potong irisan nanas bulat",
                        "4 sdm saus tomat Italia dan 1 sdt oregano kering",
                        "120 gr keju mozzarella parut",
                        "1 sdm minyak zaitun untuk olesan pinggiran roti"
                ),
                Arrays.asList(
                        "Panaskan oven pada suhu 220 derajat Celsius selama 10 menit sebelum memanggang.",
                        "Ratakan adonan pizza di atas loyang, lalu oleskan saus tomat secara merata dan taburi oregano.",
                        "Susun irisan daging ayam asap dan potongan nanas di atas saus, kemudian tutup merata dengan keju mozzarella.",
                        "Olesi bagian tepi adonan dengan minyak zaitun agar matang kecokelatan dan renyah.",
                        "Panggang selama 14 hingga 16 menit sampai keju meleleh keemasan, lalu potong sesuai selera."
                )
        ));

        recipes.add(new Recipe(
                3,
                "Avocado & Egg Toast",
                "Siti Rahmawati",
                CATEGORY_SARAPAN,
                "12 mnt",
                "Mudah",
                R.drawable.img_avocado_toast,
                160,
                "Roti sourdough panggang dengan alpukat iris segar, telur mata sapi, taburan wijen hitam putih, kucai, dan salad hijau.",
                Arrays.asList(
                        "2 lembar roti sourdough atau roti gandum tebal",
                        "1 buah alpukat matang, iris tipis memanjang",
                        "2 butir telur ayam segar",
                        "1 sdt air perasan lemon dan sejumput garam laut",
                        "1/2 sdt wijen sangrai dan irisan kucai segar",
                        "Segenggam daun selada/arugula sebagai pendamping"
                ),
                Arrays.asList(
                        "Panggang roti di atas teflon kering atau pemanggang roti hingga permukaannya renyah dan kecokelatan.",
                        "Susun irisan alpukat di atas roti panggang, lalu beri sedikit perasan lemon dan garam.",
                        "Goreng telur mata sapi dengan kuning telur setengah matang di atas teflon antilengket.",
                        "Letakkan telur di atas alpukat, taburi wijen serta irisan kucai, dan sajikan bersama salad hijau."
                )
        ));

        recipes.add(new Recipe(
                4,
                "Sate Ayam Madura",
                "Bagas Wijaya",
                CATEGORY_NUSANTARA,
                "40 mnt",
                "Sedang",
                R.drawable.img_sate_madura,
                210,
                "Tusukan ayam bakar berbumbu kecap manis di atas daun pisang dengan irisan bawang merah segar, cabai rawit, dan perasan jeruk limau.",
                Arrays.asList(
                        "500 gr daging paha ayam fillet, potong dadu 2 cm",
                        "150 gr kacang tanah goreng tanpa kulit",
                        "4 siung bawang putih dan 3 butir kemiri sangrai",
                        "4 sdm kecap manis dan 1 sdm gula merah sisir",
                        "200 ml air matang untuk mengencerkan bumbu kacang",
                        "Bawang merah iris, cabai rawit, dan jeruk limau untuk pelengkap"
                ),
                Arrays.asList(
                        "Rendam tusuk sate dalam air bersih selama 15 menit agar tidak mudah gosong saat dibakar.",
                        "Haluskan kacang tanah goreng, bawang putih, kemiri, dan gula merah, lalu masak bersama air hingga mengental dan berminyak.",
                        "Tusuk potongan ayam pada tusuk bambu, lumuri sedikit bumbu kacang dan kecap manis sebelum dibakar.",
                        "Bakar sate di atas bara api atau pemanggang sambil dibolak-balik hingga matang kecokelatan.",
                        "Sajikan hangat di atas daun pisang bersama irisan bawang merah, cabai rawit, perasan jeruk limau, dan saus kacang."
                )
        ));

        recipes.add(new Recipe(
                5,
                "French Toast Kayu Manis",
                "Clara Gunawan",
                CATEGORY_SARAPAN,
                "15 mnt",
                "Mudah",
                R.drawable.img_french_toast,
                230,
                "Irisan roti yang direndam kocokan telur susu kayu manis lalu dipanggang dengan mentega hingga keemasan harum.",
                Arrays.asList(
                        "6 potong roti baguette atau roti tawar potong miring",
                        "2 butir telur ayam dan 120 ml susu cair full cream",
                        "1/2 sdt bubuk kayu manis dan 1/2 sdt ekstrak vanila",
                        "1 sdm gula pasir",
                        "2 sdm mentega tawar untuk memanggang",
                        "Madu atau gula halus secukupnya untuk penyajian"
                ),
                Arrays.asList(
                        "Kocok telur, susu cair, gula pasir, kayu manis, dan ekstrak vanila di dalam mangkuk lebar hingga tercampur rata.",
                        "Celupkan tiap potong roti selama 15 detik per sisi agar adonan meresap tanpa membuat roti hancur.",
                        "Lelehkan mentega di teflon antilengket dengan api kecil, lalu panggang roti selama 3 menit per sisi hingga keemasan.",
                        "Angkat dan sajikan hangat bersama olesan mentega atau kucuran madu murni."
                )
        ));

        recipes.add(new Recipe(
                6,
                "Rendang Daging Padang",
                "Hendra Saputra",
                CATEGORY_NUSANTARA,
                "120 mnt",
                "Tantangan",
                R.drawable.img_rendang_padang,
                175,
                "Potongan daging sapi yang dimasak perlahan dalam santan kelapa dan rempah Minang hingga bumbu menghitam harum, nikmat disantap dengan ketupat.",
                Arrays.asList(
                        "750 gr daging sapi sandung lamur potong kotak ukuran 4 cm",
                        "1 liter santan kental dari 2 butir kelapa tua",
                        "10 butir bawang merah, 6 siung bawang putih, dan 8 buah cabai merah besar",
                        "3 cm jahe, 4 cm lengkuas memarkan, dan 2 batang serai",
                        "1 lembar daun kunyit, 4 lembar daun jeruk, dan 2 lembar daun salam",
                        "1 sdm ketumbar sangrai halus dan garam secukupnya"
                ),
                Arrays.asList(
                        "Haluskan bawang merah, bawang putih, cabai merah, jahe, dan ketumbar hingga menjadi pasta bumbu yang lembut.",
                        "Didihkan santan bersama bumbu halus, serai, lengkuas, daun kunyit, daun jeruk, dan daun salam sambil terus diaduk agar santan tidak pecah.",
                        "Masukkan potongan daging sapi saat santan mulai mengeluarkan minyak dan mengental.",
                        "Kecilkan api, lalu masak sambil diaduk berkala selama 90 hingga 120 menit sampai kuah menyusut dan berubah menjadi dedak cokelat gelap.",
                        "Sajikan rendang bersama ketupat atau nasi putih hangat."
                )
        ));

        recipes.add(new Recipe(
                7,
                "Salmon Poke Bowl",
                "Dimas Mahendra",
                CATEGORY_INTERNASIONAL,
                "20 mnt",
                "Mudah",
                R.drawable.img_salmon_poke_bowl,
                155,
                "Mangkuk nasi hangat dengan potongan salmon segar, mentimun, kol ungu, alpukat, tobiko, lembaran nori, dan saus wijen pedas.",
                Arrays.asList(
                        "200 gr fillet salmon segar, potong dadu 2 cm",
                        "2 porsi nasi hangat berbumbu cuka beras",
                        "1/2 buah mentimun dan 1/2 buah alpukat, potong dadu",
                        "50 gr kol ungu iris tipis dan 1 sdm tobiko",
                        "2 lembar nori panggang dan saus mayo wijen secukupnya",
                        "2 sdm kecap asin Jepang dan 1 sdt minyak wijen"
                ),
                Arrays.asList(
                        "Campurkan kecap asin dan minyak wijen di mangkuk kecil, lalu aduk bersama potongan salmon dan diamkan 10 menit di kulkas.",
                        "Tata nasi hangat di dasar mangkuk saji.",
                        "Susun potongan salmon, mentimun, kol ungu, dan alpukat secara rapi di atas nasi.",
                        "Tambahkan tobiko, siraman saus mayo wijen, dan selipkan lembaran nori di tepi mangkuk sebelum disajikan."
                )
        ));

        recipes.add(new Recipe(
                8,
                "Soto Betawi Kuah Susu",
                "Tari Wulandari",
                CATEGORY_NUSANTARA,
                "65 mnt",
                "Sedang",
                R.drawable.img_soto_betawi,
                200,
                "Soto daging khas Betawi berkuah gurih lembut perpaduan santan dan susu cair lengkap dengan emping melinjo, daun bawang, dan nasi putih.",
                Arrays.asList(
                        "500 gr daging sapi sengkel, rebus empuk dan potong dadu",
                        "500 ml kaldu sapi, 250 ml susu cair full cream, dan 200 ml santan sedang",
                        "8 butir bawang merah, 4 siung bawang putih, dan 3 butir kemiri",
                        "2 batang serai, 3 lembar daun salam, 2 cm kayu manis, dan 3 butir cengkeh",
                        "2 buah kentang goreng potong dadu dan 1 buah tomat merah",
                        "Emping melinjo, bawang goreng, dan jeruk limau untuk penyajian"
                ),
                Arrays.asList(
                        "Tumis bumbu halus bersama serai, daun salam, kayu manis, dan cengkeh hingga harum.",
                        "Masukkan tumisan bumbu ke dalam panci kaldu berisi potongan daging sapi rebus.",
                        "Tuangkan santan dan susu cair sambil diaduk perlahan dengan api kecil agar kuah tetap halus dan tidak pecah.",
                        "Bumbui dengan garam, gula, dan lada bubuk, lalu masak selama 15 menit hingga kuah terasa gurih seimbang.",
                        "Sajikan panas dengan emping melinjo, irisan daun bawang, bawang goreng, jeruk limau, dan nasi hangat."
                )
        ));

        recipes.add(new Recipe(
                9,
                "Spaghetti Carbonara Klasik",
                "Maya Putri",
                CATEGORY_INTERNASIONAL,
                "25 mnt",
                "Sedang",
                R.drawable.img_spaghetti_carbonara,
                190,
                "Pasta spaghetti al dente berbalut saus creamy dari kuning telur, keju parut parmesan, daging asap renyah, dan lada hitam tumbuk.",
                Arrays.asList(
                        "200 gr spaghetti kering",
                        "80 gr daging sapi asap (smoked beef), potong kecil",
                        "2 butir kuning telur dan 1 butir telur utuh",
                        "60 gr keju parmesan atau pecorino parut halus",
                        "1 sdt lada hitam tumbuk kasar dan garam secukupnya",
                        "1 sdm minyak zaitun"
                ),
                Arrays.asList(
                        "Rebus spaghetti di air mendidih bergaram hingga al dente, lalu sisihkan sekitar 80 ml air rebusan pasta.",
                        "Kocok kuning telur, telur utuh, sebagian besar keju parmesan, dan lada hitam di dalam mangkuk hingga rata.",
                        "Tumis potongan daging asap dengan minyak zaitun hingga garing kecokelatan, lalu matikan api.",
                        "Masukkan spaghetti panas dan sedikit air rebusan pasta ke dalam wajan, kemudian tuang campuran telur sambil diaduk cepat agar saus mengental lembut tanpa menggumpal.",
                        "Sajikan segera dengan taburan sisa keju parut dan lada hitam di atasnya."
                )
        ));

        recipes.add(new Recipe(
                10,
                "Bubur Ayam Komplit",
                "Fajar Nugroho",
                CATEGORY_SARAPAN,
                "35 mnt",
                "Mudah",
                R.drawable.img_bubur_ayam,
                220,
                "Bubur nasi lembut dengan siraman kuah kaldu kuning gurih, suwiran dada ayam, bawang merah goreng renyah, dan taburan seledri.",
                Arrays.asList(
                        "150 gr beras putih, cuci bersih",
                        "1,2 liter air kaldu ayam dan 1 lembar daun salam",
                        "200 gr dada ayam rebus, suwir halus",
                        "200 ml kuah kaldu kuning berbumbu kunyit dan bawang putih",
                        "2 sdm bawang merah goreng dan irisan daun seledri",
                        "Kecap manis, lada putih, dan sambal rawit sesuai selera"
                ),
                Arrays.asList(
                        "Masak beras bersama air kaldu ayam dan daun salam dengan api kecil sambil sesekali diaduk hingga menjadi bubur lembut.",
                        "Bumbui bubur dengan sedikit garam dan lada putih lalu matikan kompor.",
                        "Tuang bubur panas ke dalam mangkuk saji, lalu siram dengan kuah kaldu kuning gurih.",
                        "Tata suwiran daging ayam, bawang goreng, dan irisan seledri di atasnya, lalu sajikan hangat."
                )
        ));

        recipes.add(new Recipe(
                11,
                "Chicken Ramen Kuah Gurih",
                "Kevin Tanoto",
                CATEGORY_INTERNASIONAL,
                "40 mnt",
                "Sedang",
                R.drawable.img_chicken_ramen,
                235,
                "Semangkuk ramen hangat berkaldu wijen pedas gurih dengan suwiran ayam, telur ajitama setengah matang, sawi pakcoy, tauge, dan minyak cabai.",
                Arrays.asList(
                        "2 porsi mi ramen basah atau kering",
                        "700 ml kaldu ayam kental, 2 sdm pasta wijen (tahini), dan 2 sdm kecap asin",
                        "150 gr daging ayam panggang suwir dan 2 butir telur rebus setengah matang",
                        "2 bonggol pakcoy rebus dan segenggam tauge segar",
                        "1 sdm chili oil (minyak cabai) dan 1 sdt wijen hitam sangrai"
                ),
                Arrays.asList(
                        "Panaskan kaldu ayam bersama pasta wijen dan kecap asin dengan api sedang hingga mendidih rata.",
                        "Rebus mi ramen di panci terpisah selama 3 menit hingga kenyal, tiriskan, lalu masukkan ke mangkuk saji.",
                        "Siram mi dengan kuah kaldu wijen panas.",
                        "Tata suwiran ayam, telur setengah matang belah dua, pakcoy, dan tauge di atasnya, lalu beri minyak cabai serta taburan wijen hitam."
                )
        ));

        recipes.add(new Recipe(
                12,
                "Pancake Pisang Madu",
                "Alya Azzahra",
                CATEGORY_SARAPAN,
                "18 mnt",
                "Mudah",
                R.drawable.img_banana_pancake,
                165,
                "Tumpukan pancake lembut berwarna keemasan dengan irisan buah pisang matang dan siraman madu hangat untuk sarapan praktis.",
                Arrays.asList(
                        "120 gr tepung terigu serbaguna dan 1 sdt baking powder",
                        "1 butir telur ayam dan 150 ml susu cair",
                        "1 buah pisang ambon matang, iris bulat",
                        "1 sdm gula pasir dan 1/4 sdt garam",
                        "1 sdm mentega cair dan 2 sdm madu murni untuk topping"
                ),
                Arrays.asList(
                        "Campurkan tepung terigu, baking powder, gula pasir, dan garam dalam mangkuk.",
                        "Kocok lepas telur, susu cair, dan mentega cair, lalu tuangkan ke bahan kering dan aduk perlahan hingga adonan licin.",
                        "Panaskan wajan datar antilengket dengan api kecil, tuang 1 sendok sayur adonan dan masak hingga muncul gelembung di permukaan.",
                        "Balik pancake dan panggang 1 menit lagi hingga kedua sisi matang kecokelatan.",
                        "Susun pancake di piring saji, beri irisan pisang segar di atasnya, dan tuang madu secukupnya."
                )
        ));

        return recipes;
    }
}
