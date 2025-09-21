package com.example.news_app;

import static androidx.core.content.ContextCompat.startActivity;

import android.app.Person;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class myAdapter extends BaseAdapter {

    public ArrayList<DataList> dataList;
    public Context context;


    public myAdapter(Context context,ArrayList<DataList> dataList){
        this.context = context;
        this.dataList = dataList;
    }

    @Override
    public int getCount() {
        return dataList.size();
    }

    @Override
    public Object getItem(int i) {
        return dataList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {

        if (view == null){
            view = LayoutInflater.from(context).inflate(R.layout.news_adapter,viewGroup,false);
        }

        DataList dataLists = dataList.get(i);

        ImageView img = view.findViewById(R.id.img);
        TextView titel = view.findViewById(R.id.titel);
        TextView dec = view.findViewById(R.id.dec);

        // Load image from URL using Glide
        Glide.with(context)
                .load(dataLists.img_link) // img_link should be a String URL
                .into(img);


        titel.setText(dataLists.titel);
        dec.setText(dataLists.dec);




        return view;
    }
}
