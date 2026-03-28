package com.example.week11.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.model.Team;

import java.util.List;


public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.ViewHolder> {

    private final List<Team> items;
    private final Context context;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Team team, int position);
    }

    public TeamAdapter(Context context, List<Team> items, OnItemClickListener listener) {
        this.context = context;
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_team, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Team team = items.get(position);

        holder.tvName.setText(team.getName());
        holder.tvCountry.setText("Country: " + team.getCountry());
        holder.tvLeague.setText("League: " + team.getLeague());
        holder.tvStadium.setText("Stadium: " + team.getStadium());
        holder.tvFounded.setText("Founded: " + team.getFoundedYear());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(team, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateItems(List<Team> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCountry, tvLeague, tvStadium, tvFounded;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_team_name);
            tvCountry = itemView.findViewById(R.id.tv_team_country);
            tvLeague = itemView.findViewById(R.id.tv_team_league);
            tvStadium = itemView.findViewById(R.id.tv_team_stadium);
            tvFounded = itemView.findViewById(R.id.tv_team_founded);
        }
    }
}