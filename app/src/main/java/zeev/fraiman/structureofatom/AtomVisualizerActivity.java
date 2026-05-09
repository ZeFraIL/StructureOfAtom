package zeev.fraiman.structureofatom;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AtomVisualizerActivity extends AppCompatActivity {

    public static final String EXTRA_ATOMIC_NUMBER = "extra_atomic_number";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atom_visualizer);

        AtomView atomView = findViewById(R.id.atomView);
        Button toggleTransitionsButton = findViewById(R.id.toggleTransitionsButton);

        int atomicNumber = getIntent().getIntExtra(EXTRA_ATOMIC_NUMBER, 0);
        if (atomicNumber > 0) {
            atomView.setAtomicNumber(atomicNumber);

            ElementData.Element element = ElementData.getInstance().getElement(atomicNumber);
            if (element != null) {
                setTitle(element.getName());
            }
        }

        toggleTransitionsButton.setOnClickListener(v -> atomView.toggleTransitions());
    }
}
