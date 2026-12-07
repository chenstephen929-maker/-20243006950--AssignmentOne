package com.example.assignmentone;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    private static final int[] TOPIC_LABELS = {
            R.string.facilities,
            R.string.events,
            R.string.clubs,
            R.string.support
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        int topicIndex = getIntent().getIntExtra(MainActivity.EXTRA_TOPIC_INDEX, 0);
        showTopic(topicIndex);
    }

    private void showTopic(int topicIndex) {
        Resources resources = getResources();
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] contents = resources.getStringArray(R.array.string_array_content);
        String[] imageNames = resources.getStringArray(R.array.string_array_images);

        TextView section = findViewById(R.id.detail_section);
        TextView title = findViewById(R.id.detail_title);
        TextView content = findViewById(R.id.detail_content);
        ImageView icon = findViewById(R.id.detail_icon);

        String imageName = imageNames[topicIndex].trim();
        int imageId = resources.getIdentifier(imageName, "drawable", getPackageName());

        section.setText(TOPIC_LABELS[topicIndex]);
        title.setText(titles[topicIndex]);
        content.setText(contents[topicIndex]);
        icon.setImageResource(imageId);
    }
}