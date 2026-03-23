package com.example.movievault;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> list = new ArrayList<>();

        try {
            InputStream is = context.getAssets().open("movie_data.json");

            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");
            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {
                try {
                    JSONObject obj = array.getJSONObject(i);

                    String title = obj.optString("title", "Unknown Title");
                    String genre = obj.optString("genre", "Unknown Genre");
                    String poster = obj.optString("poster", "");

                    Integer year = parseYear(obj);

                    list.add(new Movie(title, year, genre, poster));

                } catch (Exception e) {
                    Log.e("JSON_ITEM_ERROR", e.getMessage());
                }
            }

        } catch (Exception e) {
            Log.e("JSON_FILE_ERROR", e.getMessage());
        }

        return list;
    }

    private static Integer parseYear(JSONObject obj) {
        try {
            Object y = obj.opt("year");

            if (y instanceof Integer) {
                int year = (int) y;
                return (year > 0) ? year : 0;
            }

            if (y instanceof Double) {
                return ((Double) y).intValue();
            }

            if (y instanceof String) {
                return Integer.parseInt((String) y);
            }

        } catch (Exception e) {
            Log.e("YEAR_ERROR", "Invalid year");
        }

        return 0;
    }
}