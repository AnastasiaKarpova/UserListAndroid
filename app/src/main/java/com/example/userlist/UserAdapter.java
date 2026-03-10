package com.example.userlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class UserAdapter extends BaseAdapter {
    private Context context;
    private List<UserModel> users;
    private LayoutInflater inflater;
    private SimpleDateFormat dateFormat;

    public UserAdapter(Context context, List<UserModel> users) {
        this.context = context;
        this.users = users;
        this.inflater = LayoutInflater.from(context);
        this.dateFormat = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
    }

    @Override
    public int getCount() {
        return users.size();
    }

    @Override
    public Object getItem(int position) {
        return users.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.user, parent, false);
            holder = new ViewHolder();
            holder.photo = convertView.findViewById(R.id.photo);
            holder.name = convertView.findViewById(R.id.name);
            holder.age = convertView.findViewById(R.id.age);
            holder.country = convertView.findViewById(R.id.country);
            holder.city = convertView.findViewById(R.id.city);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        UserModel user = users.get(position);
        holder.photo.setImageResource(user.getPhotoResId());
        holder.name.setText(user.getFullName());
        holder.age.setText("Возраст: " + user.getAge() + " лет");
        holder.country.setText(user.getCountry());
        holder.city.setText(user.getCity());

        return convertView;
    }

    private static class ViewHolder {
        ImageView photo;
        TextView name;
        TextView age;
        TextView country;
        TextView city;
    }
}
