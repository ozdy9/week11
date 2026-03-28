package com.example.week11.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.model.Player;

import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.ViewHolder> {

    private final List<Player> items;
    private final Context context;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Player player, int position);
    }

    public PlayerAdapter(Context context, List<Player> items, OnItemClickListener listener) {
        this.context = context;
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_player, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Player player = items.get(position);

        holder.tvName.setText(player.getName());
        holder.tvAge.setText("Age: " + player.getAge());
        holder.tvNationality.setText("Nationality: " + player.getNationality());
        holder.tvPosition.setText("Position: " + player.getPosition());
        holder.tvTeam.setText("Team: " + player.getTeam());
        holder.tvNumber.setText("Number: " + player.getNumber());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(player, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateItems(List<Player> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvAge, tvNationality, tvPosition, tvTeam, tvNumber;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_player_name);
            tvAge = itemView.findViewById(R.id.tv_player_age);
            tvNationality = itemView.findViewById(R.id.tv_player_nationality);
            tvPosition = itemView.findViewById(R.id.tv_player_position);
            tvTeam = itemView.findViewById(R.id.tv_player_team);
            tvNumber = itemView.findViewById(R.id.tv_player_number);
        }
    }
}
