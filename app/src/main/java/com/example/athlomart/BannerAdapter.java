package com.example.athlomart;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder>{

    List<Integer> bannerList;

    public BannerAdapter(List<Integer> bannerList){
        this.bannerList=bannerList;
    }

    @Override
    public BannerViewHolder onCreateViewHolder(ViewGroup parent,int viewType){

        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.banner_item,parent,false);

        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(BannerViewHolder holder,int position){

        int realPosition=position % bannerList.size();
        holder.bannerImage.setImageResource(bannerList.get(realPosition));
    }

    @Override
    public int getItemCount(){
        return Integer.MAX_VALUE;
    }

    public static class BannerViewHolder extends RecyclerView.ViewHolder{

        ImageView bannerImage;

        public BannerViewHolder(View itemView){
            super(itemView);

            bannerImage=itemView.findViewById(R.id.bannerImage);
        }
    }
}