package zeev.fraiman.structureofatom;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Map;

public class QuantumCellsActivity extends AppCompatActivity {

    public static final String EXTRA_ATOMIC_NUMBER = "extra_atomic_number";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quantum_cells);

        int atomicNumber = getIntent().getIntExtra(EXTRA_ATOMIC_NUMBER, 0);
        if (atomicNumber > 0) {
            ElementData.Element element = ElementData.getInstance().getElement(atomicNumber);
            if (element != null) {
                setTitle(element.getName() + " - Quantum Cells");
            }

            Map<String, Integer> configuration = ElectronConfigurator.configure(atomicNumber);

            RecyclerView recyclerView = findViewById(R.id.orbitalsRecyclerView);
            // A more complex layout can be achieved with a custom LayoutManager or by adding spans
            GridLayoutManager layoutManager = new GridLayoutManager(this, 5); 
            recyclerView.setLayoutManager(layoutManager);

            OrbitalAdapter adapter = new OrbitalAdapter(configuration);
            recyclerView.setAdapter(adapter);
        }
    }
}
