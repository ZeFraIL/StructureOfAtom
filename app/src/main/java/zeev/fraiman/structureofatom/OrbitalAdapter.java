package zeev.fraiman.structureofatom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrbitalAdapter extends RecyclerView.Adapter<OrbitalAdapter.OrbitalViewHolder> {

    private final List<OrbitalCell> orbitalCells = new ArrayList<>();

    public OrbitalAdapter(Map<String, Integer> configuration) {
        prepareOrbitalCells(configuration);
    }

    private void prepareOrbitalCells(Map<String, Integer> configuration) {
        for (Map.Entry<String, Integer> entry : configuration.entrySet()) {
            String subshell = entry.getKey();
            int electrons = entry.getValue();
            int numOrbitals = getNumOrbitals(subshell);

            int[] cellFills = new int[numOrbitals];
            // Hund's Rule: fill with spin-up electrons first
            for (int i = 0; i < electrons && i < numOrbitals; i++) {
                cellFills[i]++;
            }
            // Then fill with spin-down electrons
            for (int i = 0; i < electrons - numOrbitals && i < numOrbitals; i++) {
                cellFills[i]++;
            }

            for (int fill : cellFills) {
                orbitalCells.add(new OrbitalCell(subshell, fill));
            }
        }
    }

    private int getNumOrbitals(String subshell) {
        if (subshell.contains("s")) return 1;
        if (subshell.contains("p")) return 3;
        if (subshell.contains("d")) return 5;
        if (subshell.contains("f")) return 7;
        return 0;
    }

    @NonNull
    @Override
    public OrbitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_orbital_cell, parent, false);
        return new OrbitalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrbitalViewHolder holder, int position) {
        holder.bind(orbitalCells.get(position));
    }

    @Override
    public int getItemCount() {
        return orbitalCells.size();
    }

    static class OrbitalViewHolder extends RecyclerView.ViewHolder {
        private final OrbitalCellView orbitalCellView;
        private final TextView subshellNameTextView;

        public OrbitalViewHolder(@NonNull View itemView) {
            super(itemView);
            orbitalCellView = itemView.findViewById(R.id.orbitalCellView);
            subshellNameTextView = itemView.findViewById(R.id.subshellNameTextView);
        }

        public void bind(OrbitalCell cell) {
            orbitalCellView.setElectronCount(cell.electronCount);
            subshellNameTextView.setText(cell.subshellName);
        }
    }

    private static class OrbitalCell {
        final String subshellName;
        final int electronCount;

        OrbitalCell(String subshellName, int electronCount) {
            this.subshellName = subshellName;
            this.electronCount = electronCount;
        }
    }
}
