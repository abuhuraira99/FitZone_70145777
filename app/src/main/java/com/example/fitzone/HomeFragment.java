package com.example.fitzone;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

/**
 * Task 6: Home tab.
 * Welcomes the member by name and shows a banner that changes on every tap.
 */
public class HomeFragment extends Fragment {

    // The three banner pictures and their captions
    private final int[] banners = {R.drawable.banner_gym, R.drawable.banner_pool, R.drawable.banner_cricket};
    private final String[] captions = {"Gym", "Swimming Pool", "Cricket Ground"};

    // Which picture is showing right now
    private int current = 0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvWelcome = view.findViewById(R.id.tvWelcome);
        ImageView ivBanner = view.findViewById(R.id.ivBanner);
        TextView tvBannerCaption = view.findViewById(R.id.tvBannerCaption);

        // Name sent by MainActivity through setArguments()
        String name = "Member";
        if (getArguments() != null) {
            name = getArguments().getString("name");
        }
        tvWelcome.setText("Welcome, " + name + "!");

        ivBanner.setImageResource(banners[current]);
        tvBannerCaption.setText(captions[current]);

        // Every tap moves to the next picture, and after the last one it starts again
        ivBanner.setOnClickListener(v -> {
            current = current + 1;
            if (current == banners.length) {
                current = 0;
            }
            ivBanner.setImageResource(banners[current]);
            tvBannerCaption.setText(captions[current]);
        });

        return view;
    }
}
