package com.example.perpustakaanapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.perpustakaanapp.FormBukuActivity;
import com.example.perpustakaanapp.R;
import com.example.perpustakaanapp.model.Buku;

import java.util.ArrayList;

public class BukuAdapter extends RecyclerView.Adapter<BukuAdapter.ViewHolder> implements Filterable {

    private final Context context;
    private final ArrayList<Buku> listBuku;
    private final ArrayList<Buku> listFilter;

    public BukuAdapter(Context context, ArrayList<Buku> listBuku) {
        this.context = context;
        this.listBuku = new ArrayList<>();
        this.listFilter = new ArrayList<>();

        setData(listBuku);
    }

    // Update data adapter
    public void setData(ArrayList<Buku> data) {

        listBuku.clear();
        listBuku.addAll(data);

        listFilter.clear();
        listFilter.addAll(data);

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_buku, parent, false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Buku buku = listBuku.get(position);

        holder.txtJudul.setText(buku.getJudul());
        holder.txtKode.setText("Kode : " + buku.getKodeBuku());
        holder.txtPenulis.setText(buku.getPenulis());
        holder.txtTahun.setText("Tahun : " + buku.getTahun());

        View.OnClickListener listener = v -> {

            Intent intent = new Intent(context, FormBukuActivity.class);

            intent.putExtra("kode", buku.getKodeBuku());
            intent.putExtra("judul", buku.getJudul());
            intent.putExtra("penulis", buku.getPenulis());
            intent.putExtra("tahun", buku.getTahun());

            context.startActivity(intent);

        };

        holder.itemView.setOnClickListener(listener);

        if (holder.txtEdit != null) {
            holder.txtEdit.setOnClickListener(listener);
        }

    }

    @Override
    public int getItemCount() {
        return listBuku.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtJudul;
        TextView txtKode;
        TextView txtPenulis;
        TextView txtTahun;
        TextView txtEdit;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtJudul = itemView.findViewById(R.id.txtJudul);
            txtKode = itemView.findViewById(R.id.txtKode);
            txtPenulis = itemView.findViewById(R.id.txtPenulis);
            txtTahun = itemView.findViewById(R.id.txtTahun);

            txtEdit = itemView.findViewById(R.id.txtEdit);

        }
    }

    @Override
    public Filter getFilter() {

        return new Filter() {

            @Override
            protected FilterResults performFiltering(CharSequence constraint) {

                ArrayList<Buku> filteredList = new ArrayList<>();

                if (constraint == null || constraint.toString().trim().isEmpty()) {

                    filteredList.addAll(listFilter);

                } else {

                    String keyword = constraint.toString().toLowerCase().trim();

                    for (Buku buku : listFilter) {

                        if (buku.getKodeBuku().toLowerCase().contains(keyword)
                                || buku.getJudul().toLowerCase().contains(keyword)
                                || buku.getPenulis().toLowerCase().contains(keyword)
                                || buku.getTahun().toLowerCase().contains(keyword)) {

                            filteredList.add(buku);

                        }

                    }

                }

                FilterResults results = new FilterResults();
                results.values = filteredList;

                return results;

            }

            @Override
            @SuppressWarnings("unchecked")
            protected void publishResults(CharSequence constraint, FilterResults results) {

                listBuku.clear();
                listBuku.addAll((ArrayList<Buku>) results.values);

                notifyDataSetChanged();

            }

        };

    }

}