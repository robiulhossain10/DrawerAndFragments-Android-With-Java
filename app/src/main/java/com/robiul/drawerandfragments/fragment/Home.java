package com.robiul.drawerandfragments.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.robiul.drawerandfragments.R;


public class Home extends Fragment {

EditText namE,passWord;

Button LoginBTN;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home,container,false);

        namE = view.findViewById(R.id.etName);
        passWord = view.findViewById(R.id.etPassword);
        LoginBTN = view.findViewById(R.id.btnLogin);

        LoginBTN.setOnClickListener(v->{
            Toast.makeText(getContext(),"Button Clicked From Fragments",Toast.LENGTH_SHORT).show();
        });
                return view;
    }
}