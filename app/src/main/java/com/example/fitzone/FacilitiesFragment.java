package com.example.fitzone;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;

/**
 * Task 4 and Task 6: Facilities tab.
 * The facilities live in an ArrayList and a for-each loop builds the text.
 */
public class FacilitiesFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_facilities, container, false);

        TextView tvFacilityCount = view.findViewById(R.id.tvFacilityCount);
        TextView tvFacilities = view.findViewById(R.id.tvFacilities);

        // The four facilities of the UOL Sports Complex
        ArrayList<String> facilities = new ArrayList<>();
        facilities.add("Gym");
        facilities.add("Swimming Pool");
        facilities.add("Cricket Ground");
        facilities.add("Squash Courts");

        // for-each loop: add every facility on its own line
        String text = "";
        for (String facility : facilities) {
            text = text + "•   " + facility + "\n";
        }

        tvFacilities.setText(text.trim());
        tvFacilityCount.setText(facilities.size() + " facilities open to members");

        return view;
    }
}
