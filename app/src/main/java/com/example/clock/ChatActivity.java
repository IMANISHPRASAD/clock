package com.example.clock;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText editMessage;
    Button btnSend;

    List<Message> messageList;
    ChatAdapter chatAdapter;

    DatabaseReference chatRef;

    String myName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // ✅ USER NAME FROM INTENT
        myName = getIntent().getStringExtra("USER_NAME");
        if (myName == null) myName = "Unknown";

        recyclerView = findViewById(R.id.recyclerViewChat);
        editMessage = findViewById(R.id.editMessage);
        btnSend = findViewById(R.id.btnSend);

        messageList = new ArrayList<>();
        chatAdapter = new ChatAdapter(messageList, myName);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(chatAdapter);

        chatRef = FirebaseDatabase.getInstance()
                .getReference("chat_room_1111")
                .child("messages");

        // 🔥 SEND MESSAGE
        btnSend.setOnClickListener(v -> {
            String msg = editMessage.getText().toString().trim();
            if (msg.isEmpty()) return;

            String key = chatRef.push().getKey();
            if (key == null) return;

            Message message = new Message(myName, msg);
            chatRef.child(key).setValue(message);

            editMessage.setText("");
        });

        // 🔥 READ + SEEN LOGIC
        chatRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                messageList.clear();

                for (DataSnapshot snap : snapshot.getChildren()) {
                    Message m = snap.getValue(Message.class);

                    if (m != null) {
                        messageList.add(m);

                        // ✅ agar message mera nahi hai
                        // aur abhi tak seen nahi hai
                        if (!m.sender.equals(myName) && !m.seen) {
                            snap.getRef().child("seen").setValue(true);
                        }
                    }
                }

                chatAdapter.notifyDataSetChanged();

                if (!messageList.isEmpty()) {
                    recyclerView.scrollToPosition(messageList.size() - 1);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) { }
        });
    }

    // 🔥 APP SE BAHAR JAATE HI DELETE RULE
    @Override
    protected void onDestroy() {
        super.onDestroy();

        chatRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                for (DataSnapshot snap : snapshot.getChildren()) {
                    Message m = snap.getValue(Message.class);

                    if (m == null) continue;

                    // ✅ delete tabhi:
                    // 1️⃣ message mera ho
                    // 2️⃣ receiver ne seen kar liya ho
                    if (m.sender.equals(myName) && m.seen) {
                        snap.getRef().removeValue();
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) { }
        });
    }
}
