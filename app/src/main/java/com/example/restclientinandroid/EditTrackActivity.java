package com.example.restclientinandroid;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;

public class EditTrackActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_edit_track);

        EditText title = findViewById(R.id.edtTitle);
        EditText singer = findViewById(R.id.edtSinger);

        String id = getIntent().getStringExtra("id");
        title.setText(getIntent().getStringExtra("title"));
        singer.setText(getIntent().getStringExtra("singer"));

        TrackService service = RetrofitClient.getInstance().create(TrackService.class);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            Track t = new Track();
            t.title = title.getText().toString();
            t.singer = singer.getText().toString();
            service.updateTrack(id, t).enqueue(new EmptyCallback());
            finish();
        });

        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            service.deleteTrack(id).enqueue(new EmptyCallback());
            finish();
        });
    }

    static class EmptyCallback implements retrofit2.Callback<Void> {
        public void onResponse(Call<Void> c, retrofit2.Response<Void> r) {}
        public void onFailure(Call<Void> c, Throwable t) {}
    }
}
