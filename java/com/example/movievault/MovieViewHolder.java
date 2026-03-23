package com.example.movievault;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class MovieViewHolder extends RecyclerView.ViewHolder {

    TextView title, year, genre;

    public MovieViewHolder(View itemView) {
        super(itemView);
        title = itemView.findViewById(R.id.textTitle);
        year = itemView.findViewById(R.id.textYear);
        genre = itemView.findViewById(R.id.textGenre);
    }

    public void bind(Movie movie) {
        title.setText(movie.getTitle());

        if (movie.getYear() == 0) {
            year.setText("Year: Unknown");
        } else {
            year.setText("Year: " + movie.getYear());
        }

        genre.setText(movie.getGenre());
    }
}