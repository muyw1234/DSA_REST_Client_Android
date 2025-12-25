package com.example.restclientinandroid;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import retrofit2.*;

public class MainActivity extends AppCompatActivity {

    TrackService service;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        service = RetrofitClient.getInstance().create(TrackService.class);

        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        loadTracks(recycler);
    }

    private void loadTracks(RecyclerView recycler) {
        service.getTracks().enqueue(new Callback<List<Track>>() {
            @Override
            public void onResponse(Call<List<Track>> call, Response<List<Track>> res) {
                recycler.setAdapter(
                        new TrackAdapter(res.body(), track -> {
                            Intent i = new Intent(MainActivity.this, EditTrackActivity.class);
                            i.putExtra("id", track.id);
                            i.putExtra("title", track.title);
                            i.putExtra("singer", track.singer);
                            startActivity(i);
                        })
                );
            }

            @Override
            public void onFailure(Call<List<Track>> call, Throwable t) {}
        });
    }
}
