package com.example.clock;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {

    private final List<Message> messageList;
    private final String myName;

    public ChatAdapter(List<Message> messageList, String myName) {
        this.messageList = messageList;
        this.myName = myName;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_chat_message, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {

        Message message = messageList.get(position);
        holder.txtMessage.setText(message.text);

        LinearLayout.LayoutParams params =
                (LinearLayout.LayoutParams) holder.txtMessage.getLayoutParams();

        if (message.sender.equals(myName)) {
            // 👉 RIGHT SIDE (ME)
            params.gravity = Gravity.END;
            holder.container.setGravity(Gravity.END);
            holder.txtMessage.setBackgroundResource(R.drawable.bg_right);
        } else {
            // 👉 LEFT SIDE (OTHER)
            params.gravity = Gravity.START;
            holder.container.setGravity(Gravity.START);
            holder.txtMessage.setBackgroundResource(R.drawable.bg_left);
        }

        holder.txtMessage.setLayoutParams(params);
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    public static class ChatViewHolder extends RecyclerView.ViewHolder {

        LinearLayout container;
        TextView txtMessage;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            container = itemView.findViewById(R.id.messageContainer);
            txtMessage = itemView.findViewById(R.id.txtMessage);
        }
    }
}
