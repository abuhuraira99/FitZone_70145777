package com.example.fitzone;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

/**
 * Task 6: Profile tab.
 * Reads the Bundle from MainActivity, creates a Member and shows its details.
 */
public class ProfileFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView tvInitial = view.findViewById(R.id.tvInitial);
        TextView tvName = view.findViewById(R.id.tvName);
        TextView tvEmail = view.findViewById(R.id.tvEmail);
        TextView tvMemberId = view.findViewById(R.id.tvMemberId);

        // Bundle sent by MainActivity with setArguments()
        Bundle args = getArguments();
        if (args != null) {
            String name = args.getString("name");
            String sapId = args.getString("sapId");
            String email = args.getString("email");

            // Create a Member object from the data (Task 4 class)
            Member member = new Member(name, sapId, email);

            tvName.setText(member.getName());
            tvEmail.setText(member.getEmail());
            tvMemberId.setText(member.getMemberId());
            // First letter of the name inside the white circle
            tvInitial.setText(member.getName().substring(0, 1).toUpperCase());
        }

        return view;
    }
}
