package juliana.colb.forex2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class ForexAdapter extends RecyclerView.Adapter<ForexViewHolder> {

    public ForexAdapter(List<ForexModel> _forexModelList) {
        this._forexModelList = _forexModelList;
    }

    public List<ForexModel> _forexModelList;

    @NonNull
    @Override
    public ForexViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.layoutforex, parent,false);
        return new ForexViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ForexViewHolder holder, int position) {
        ForexModel item = _forexModelList.get(position);

        holder.kodeTextView.setText(item.code);
        holder.namaTextView.setText(item.name);
        holder.kursTextView.setText(String.format(Locale.US, "%,.2f", item.rate));
    }

    @Override
    public int getItemCount() {
        return _forexModelList.size();
    }
}
