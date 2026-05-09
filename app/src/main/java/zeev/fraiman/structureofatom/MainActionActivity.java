package zeev.fraiman.structureofatom;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;

public class MainActionActivity extends AppCompatActivity implements ElementAdapter.OnElementClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_action);

        RecyclerView recyclerView = findViewById(R.id.elementsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<ElementData.Element> elements = ElementData.getInstance().getAllElements();
        ElementAdapter adapter = new ElementAdapter(elements, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onElementClick(ElementData.Element element) {
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_element_details, null);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        final AlertDialog dialog = builder.create();

        TextView dialogTitle = dialogView.findViewById(R.id.dialogTitle);
        TextView dialogMessage = dialogView.findViewById(R.id.dialogMessage);
        Button btnModel = dialogView.findViewById(R.id.btnModel);
        Button btnCells = dialogView.findViewById(R.id.btnCells);
        Button btnDiagram = dialogView.findViewById(R.id.btnDiagram);
        Button btnClose = dialogView.findViewById(R.id.btnClose);

        // Set Content
        dialogTitle.setText(element.getName() + " (" + element.getSymbol() + ")");

        Map<String, Integer> configuration = ElectronConfigurator.configure(element.getAtomicNumber());
        StringBuilder configString = new StringBuilder();
        for (Map.Entry<String, Integer> entry : configuration.entrySet()) {
            configString.append(entry.getKey()).append(entry.getValue()).append(" ");
        }
        int protons = element.getAtomicNumber();
        int neutrons = (int) Math.round(element.getMass()) - protons;
        String message = "Protons: " + protons + "\n"
                + "Neutrons: " + neutrons + "\n\n"
                + "Electron Configuration:\n" + configString.toString().trim();
        dialogMessage.setText(message);

        // Set Listeners
        btnModel.setOnClickListener(v -> {
            Intent intent = new Intent(MainActionActivity.this, AtomVisualizerActivity.class);
            intent.putExtra(AtomVisualizerActivity.EXTRA_ATOMIC_NUMBER, element.getAtomicNumber());
            startActivity(intent);
            dialog.dismiss();
        });

        btnCells.setOnClickListener(v -> {
            Intent intent = new Intent(MainActionActivity.this, QuantumCellsActivity.class);
            intent.putExtra(QuantumCellsActivity.EXTRA_ATOMIC_NUMBER, element.getAtomicNumber());
            startActivity(intent);
            dialog.dismiss();
        });

        btnDiagram.setOnClickListener(v -> {
            Intent intent = new Intent(MainActionActivity.this, EnergyLevelActivity.class);
            intent.putExtra(EnergyLevelActivity.EXTRA_ATOMIC_NUMBER, element.getAtomicNumber());
            startActivity(intent);
            dialog.dismiss();
        });

        btnClose.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }
}
