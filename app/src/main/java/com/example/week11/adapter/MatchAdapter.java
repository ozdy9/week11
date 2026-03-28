package com.example.week11.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.model.Match;

import java.util.List;


public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {

    private final List<Match> items;
    private final Context context;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Match match, int position);
    }

    public MatchAdapter(Context context, List<Match> items, OnItemClickListener listener) {
        this.context = context;
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_match, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Match match = items.get(position);

        holder.tvName.setText(match.getName());
        holder.tvScore.setText("Score: " + match.getScore());
        holder.tvLeague.setText("League: " + match.getLeague());
        holder.tvDate.setText("Date: " + match.getDate());
        holder.tvStadium.setText("Stadium: " + match.getStadium());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(match, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateItems(List<Match> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvScore, tvLeague, tvDate, tvStadium;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_match_name);
            tvScore = itemView.findViewById(R.id.tv_match_score);
            tvLeague = itemView.findViewById(R.id.tv_match_league);
            tvDate = itemView.findViewById(R.id.tv_match_date);
            tvStadium = itemView.findViewById(R.id.tv_match_stadium);
        }
    }
}
