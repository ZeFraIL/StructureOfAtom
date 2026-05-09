package zeev.fraiman.structureofatom;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class EnergyLevelActivity extends AppCompatActivity {

    public static final String EXTRA_ATOMIC_NUMBER = "extra_atomic_number";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_energy_level);

        EnergyLevelView energyLevelView = findViewById(R.id.energyLevelView);

        int atomicNumber = getIntent().getIntExtra(EXTRA_ATOMIC_NUMBER, 0);
        if (atomicNumber > 0) {
            energyLevelView.setAtomicNumber(atomicNumber);
            ElementData.Element element = ElementData.getInstance().getElement(atomicNumber);
            if (element != null) {
                setTitle("Диаграмма уровней (" + element.getName() + ")");
            }
        } else {
            setTitle("Диаграмма уровней");
        }
    }
}
