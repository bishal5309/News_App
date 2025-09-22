package com.example.news_app;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public ArrayList<DataList> dataList;
    ListView listView;
    myAdapter myAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handle system window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize ListView and data
        listView = findViewById(R.id.list_item);
        dataList = new ArrayList<>();

        // Add sample data
        dataList.add(new DataList(
                "https://static0.colliderimages.com/wordpress/wp-content/uploads/2021/11/one-piece-anime.jpg",
                "One_Piece",
                "One Piece (stylized in all caps) is a Japanese manga series written and illustrated by Eiichiro Oda. It follows the adventures of Monkey D. Luffy and his crew, the Straw Hat Pirates, as he explores the Grand Line in search of the mythical treasure known as the \"One Piece\" to become the next King of the Pirates.\n\n" +
                        "The manga has been serialized in Shueisha's shōnen manga magazine Weekly Shōnen Jump since July 1997, with its chapters compiled in 112 tankōbon volumes as of July 2025. It was licensed for an English language release in North America and the United Kingdom by Viz Media and in Australia by Madman Entertainment. Becoming a media franchise, it has been adapted into a festival film by Production I.G, and an anime series by Toei Animation, which premiered in October 1999. Additionally, Toei has developed 14 animated feature films and one original video animation. Several companies have developed various types of merchandising and media, such as a trading card game and video games. Netflix released a live action TV series adaptation in 2023.\n\n" +
                        "One Piece has received praise for its storytelling, expansive worldbuilding, art, characterization, and humor. It is regarded by critics and readers as one of the greatest manga series of all time. By August 2022, it had over 516.6 million copies in circulation worldwide, making it the best-selling manga series ever and the best-selling comic series in volume format. It holds various publishing records, including the highest initial print run for any book in Japan. In 2015 and 2022, it set the Guinness World Records for \"most copies published for the same comic book series by a single author\". It was the best-selling manga for 11 consecutive years (2008–2018) and remains the only series with over 3 million initial prints for over ten years, as well as the only one with every of its over 100 published tankōbon volumes selling over 1 million copies. Since 2008, it has consistently ranked first in Oricon's weekly comic chart."
        )); dataList.add(new DataList(
                "https://m.media-amazon.com/images/S/pv-target-images/9490e705062acdbdec558a35b2cf24a8a6c65f8c945382c4d6f7836186bdc0bc.jpg",
                "Attack_On_Titan",
                "Attack on Titan (Japanese: 進撃の巨人, Hepburn: Shingeki no Kyojin; lit. 'The Advancing Giant') is a Japanese manga series written and illustrated by Hajime Isayama. Set in a world where humanity is forced to live in cities surrounded by three enormous walls that protect them from gigantic man-eating humanoids referred to as Titans, the story follows Eren Yeager, an adolescent boy who vows to exterminate the Titans after they bring about the destruction of his hometown and the death of his mother. It was serialized in Kodansha's monthly magazine Bessatsu Shōnen Magazine from September 2009 to April 2021, with its chapters collected in 34 tankōbon volumes.\n" +
                        "\n" +
                        "An anime television series was produced by Wit Studio (seasons 1–3) and MAPPA (season 4). A 25-episode first season was broadcast from April to September 2013, followed by a 12-episode second season broadcast from April to June 2017. A 22-episode third season was broadcast in two parts, with the first 12 episodes airing from July to October 2018 and the last 10 episodes airing from April to July 2019. A fourth and final season premiered in December 2020, airing 16 episodes in its first part. A second part consisting of 12 episodes aired from January to April 2022, and the third and fourth parts aired in two specials; the first premiered in March 2023, and the second premiered in November 2023.\n" +
                        "\n" +
                        "Attack on Titan has been met with critical and commercial success. By November 2023, the manga had over 140 million copies in circulation, making it one of the best-selling manga series of all time. It has won several awards, including the Kodansha Manga Award, the Attilio Micheluzzi Award, and the Harvey Award."
        ));


        // Set adapter
        myAdapter = new myAdapter(this, dataList);
        listView.setAdapter(myAdapter);

        // Handle item click
        myAdapter adapter = new myAdapter(this, dataList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                DataList dataList1 = dataList.get(i);



                Details_activity.TITLE = dataList1.titel;
                Details_activity.DEC = dataList1.dec;


                ImageView img = view.findViewById(R.id.img);
                Bitmap bitmap = ((BitmapDrawable) img.getDrawable()).getBitmap();
                Details_activity.IMAGE = bitmap;


                Intent intent = new Intent(MainActivity.this, Details_activity.class);
                startActivity(intent);
            }
        });
    }
}
