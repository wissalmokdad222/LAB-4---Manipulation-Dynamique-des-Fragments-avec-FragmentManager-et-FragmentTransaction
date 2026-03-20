package com.example.fragmentslab;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button btn1, btn2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn1 = findViewById(R.id.btnFragment1);
        btn2 = findViewById(R.id.btnFragment2);

        if (savedInstanceState == null) {
            replaceFragment(new FragmentOne(), "FRAG1", false);
        }

        btn1.setOnClickListener(v -> replaceFragment(new FragmentOne(), "FRAG1", true));
        btn2.setOnClickListener(v -> replaceFragment(new FragmentTwo(), "FRAG2", true));
    }

    private void replaceFragment(Fragment fragment, String tag, boolean addToBackStack) {
        FragmentManager fm = getSupportFragmentManager();

        Fragment current = fm.findFragmentByTag(tag);
        if (current != null && current.isVisible()) {
            return;
        }

        FragmentTransaction ft = fm.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container, fragment, tag);

        if (addToBackStack) {
            ft.addToBackStack(tag);
        }

        ft.commitAllowingStateLoss();
    }
}