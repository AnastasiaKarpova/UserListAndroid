package com.example.userlist;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ListView listView;
    private UserAdapter userAdapter;
    private UserGenerator userGenerator;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        userGenerator = new UserGenerator();
        List<UserModel> users = userGenerator.generateUsers(100);
        userAdapter = new UserAdapter(this, users);
        listView.setAdapter(userAdapter);


    }
}