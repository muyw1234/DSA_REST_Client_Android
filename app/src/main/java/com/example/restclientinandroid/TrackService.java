package com.example.restclientinandroid;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface TrackService {

    @GET("tracks")
    Call<List<Track>> getTracks();

    @POST("tracks")
    Call<Void> addTrack(@Body Track track);

    @PUT("tracks/{id}")
    Call<Void> updateTrack(@Path("id") String id, @Body Track track);

    @DELETE("tracks/{id}")
    Call<Void> deleteTrack(@Path("id") String id);
}
