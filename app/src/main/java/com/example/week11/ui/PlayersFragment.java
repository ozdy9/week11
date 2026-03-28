package com.example.week11.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.week11.R;
import com.example.week11.adapter.PlayerAdapter;
import com.example.week11.data.DataProvider;
import com.example.week11.model.Player;
import com.example.week11.repository.PlayerRepository;

import java.util.ArrayList;
import java.util.List;

public class PlayersFragment extends Fragment {

    private RecyclerView recyclerPlayers;
    public PlayerAdapter adapter;
    public PlayerRepository playerRepository;

    public PlayersFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_players, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initViews(view);
        setupRepository();
        setupRecyclerView();
    }


    private void initViews(View view) {
        recyclerPlayers = view.findViewById(R.id.recycler_players);
    }


    private void setupRepository() {
        playerRepository = new PlayerRepository();
        DataProvider dataProvider = new DataProvider();

        for (Player player : dataProvider.createSamplePlayers()) {
            playerRepository.add(player);
        }
    }

    private void setupRecyclerView() {
        recyclerPlayers.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new PlayerAdapter(requireContext(), new ArrayList<>(), (player, position) ->
                Toast.makeText(requireContext(),
                        "Selected: " + player.getName(),
                        Toast.LENGTH_SHORT).show()
        );

        recyclerPlayers.setAdapter(adapter);
        adapter.updateItems(playerRepository.getAll());
    }

    public void filterPlayers(String query) {
        if (query == null || query.trim().isEmpty()) {
            adapter.updateItems(playerRepository.getAll());
            return;
        }

        String lowerQuery = query.toLowerCase();
        List<Player> filtered = playerRepository.filter(player ->
                player.getName().toLowerCase().contains(lowerQuery) ||
                        player.getPosition().toLowerCase().contains(lowerQuery) ||
                        player.getTeam().toLowerCase().contains(lowerQuery)
        );

        adapter.updateItems(filtered);
    }
}