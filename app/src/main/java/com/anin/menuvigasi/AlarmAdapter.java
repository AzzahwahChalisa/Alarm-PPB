package com.anin.menuvigasi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.ViewHolder> {

    private final ArrayList<Alarm> alarmList;

    public AlarmAdapter(ArrayList<Alarm> alarmList) {
        this.alarmList = alarmList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(
                        R.layout.item_alarm,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Alarm alarm = alarmList.get(position);

        holder.tvNama.setText(alarm.getNama());
        holder.tvJam.setText(alarm.getJam());

        holder.switchAlarm.setChecked(
                alarm.isAktif()
        );

        holder.switchAlarm.setOnCheckedChangeListener(
                (buttonView, isChecked) ->
                        alarm.setAktif(isChecked)
        );
    }

    @Override
    public int getItemCount() {
        return alarmList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNama;
        TextView tvJam;
        Switch switchAlarm;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama = itemView.findViewById(R.id.tvNama);
            tvJam = itemView.findViewById(R.id.tvJam);
            switchAlarm = itemView.findViewById(R.id.switchAlarm);
        }
    }
}