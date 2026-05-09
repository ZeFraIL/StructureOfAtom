package zeev.fraiman.structureofatom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ElementAdapter extends RecyclerView.Adapter<ElementAdapter.ElementViewHolder> {

    private final List<ElementData.Element> elements;
    private final OnElementClickListener listener;

    public ElementAdapter(List<ElementData.Element> elements, OnElementClickListener listener) {
        this.elements = elements;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ElementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_element, parent, false);
        return new ElementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ElementViewHolder holder, int position) {
        ElementData.Element element = elements.get(position);
        holder.bind(element, listener);
    }

    @Override
    public int getItemCount() {
        return elements.size();
    }

    static class ElementViewHolder extends RecyclerView.ViewHolder {

        private final TextView symbolTextView;
        private final TextView nameTextView;

        public ElementViewHolder(@NonNull View itemView) {
            super(itemView);
            symbolTextView = itemView.findViewById(R.id.elementSymbolTextView);
            nameTextView = itemView.findViewById(R.id.elementNameTextView);
        }

        public void bind(final ElementData.Element element, final OnElementClickListener listener) {
            symbolTextView.setText(element.getSymbol());
            nameTextView.setText(element.getName());
            itemView.setOnClickListener(v -> listener.onElementClick(element));
        }
    }

    public interface OnElementClickListener {
        void onElementClick(ElementData.Element element);
    }
}
