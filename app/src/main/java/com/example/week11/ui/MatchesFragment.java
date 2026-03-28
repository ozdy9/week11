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
import com.example.week11.adapter.MatchAdapter;
import com.example.week11.data.DataProvider;
import com.example.week11.model.Match;
import com.example.week11.repository.MatchRepository;

import java.util.ArrayList;
import java.util.List;


public class MatchesFragment extends Fragment {

    private RecyclerView recyclerMatches;
    public MatchAdapter adapter;
    public MatchRepository matchRepository;

    public MatchesFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_matches, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initViews(view);
        setupRepository();
        setupRecyclerView();
    }


    private void initViews(View view) {
        recyclerMatches = view.findViewById(R.id.recycler_matches);
    }


    private void setupRepository() {
        matchRepository = new MatchRepository();
        DataProvider dataProvider = new DataProvider();

        for (Match match : dataProvider.createSampleMatches()) {
            matchRepository.add(match);
        }
    }

    private void setupRecyclerView() {
        recyclerMatches.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new MatchAdapter(requireContext(), new ArrayList<>(), (match, position) ->
                Toast.makeText(requireContext(),
                        "Selected: " + match.getName(),
                        Toast.LENGTH_SHORT).show()
        );

        recyclerMatches.setAdapter(adapter);
        adapter.updateItems(matchRepository.getAll());
    }


    public void filterMatches(String query) {
        if (query == null || query.trim().isEmpty()) {
            adapter.updateItems(matchRepository.getAll());
            return;
        }

        String lowerQuery = query.toLowerCase();
        List<Match> filtered = matchRepository.filter(match ->
                match.getHomeTeam().toLowerCase().contains(lowerQuery) ||
                        match.getAwayTeam().toLowerCase().contains(lowerQuery) ||
                        match.getLeague().toLowerCase().contains(lowerQuery)
        );

        adapter.updateItems(filtered);
    }
}