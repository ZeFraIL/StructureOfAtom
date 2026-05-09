package zeev.fraiman.structureofatom;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ElementData {

    private static final ElementData instance = new ElementData();

    private final Map<Integer, Element> elements = new HashMap<>();

    private ElementData() {
        // Populate with data up to atomic number 20
        elements.put(1, new Element(1, "H", "Hydrogen", 1.008));
        elements.put(2, new Element(2, "He", "Helium", 4.0026));
        elements.put(3, new Element(3, "Li", "Lithium", 6.94));
        elements.put(4, new Element(4, "Be", "Beryllium", 9.0122));
        elements.put(5, new Element(5, "B", "Boron", 10.81));
        elements.put(6, new Element(6, "C", "Carbon", 12.011));
        elements.put(7, new Element(7, "N", "Nitrogen", 14.007));
        elements.put(8, new Element(8, "O", "Oxygen", 15.999));
        elements.put(9, new Element(9, "F", "Fluorine", 18.998));
        elements.put(10, new Element(10, "Ne", "Neon", 20.180));
        elements.put(11, new Element(11, "Na", "Sodium", 22.990));
        elements.put(12, new Element(12, "Mg", "Magnesium", 24.305));
        elements.put(13, new Element(13, "Al", "Aluminium", 26.982));
        elements.put(14, new Element(14, "Si", "Silicon", 28.085));
        elements.put(15, new Element(15, "P", "Phosphorus", 30.974));
        elements.put(16, new Element(16, "S", "Sulfur", 32.06));
        elements.put(17, new Element(17, "Cl", "Chlorine", 35.45));
        elements.put(18, new Element(18, "Ar", "Argon", 39.948));
        elements.put(19, new Element(19, "K", "Potassium", 39.098));
        elements.put(20, new Element(20, "Ca", "Calcium", 40.078));
    }

    public static ElementData getInstance() {
        return instance;
    }

    public Element getElement(int atomicNumber) {
        return elements.get(atomicNumber);
    }

    public List<Element> getAllElements() {
        return new ArrayList<>(elements.values());
    }

    public static class Element {
        private final int atomicNumber;
        private final String symbol;
        private final String name;
        private final double mass;

        public Element(int atomicNumber, String symbol, String name, double mass) {
            this.atomicNumber = atomicNumber;
            this.symbol = symbol;
            this.name = name;
            this.mass = mass;
        }

        public int getAtomicNumber() {
            return atomicNumber;
        }

        public String getSymbol() {
            return symbol;
        }

        public String getName() {
            return name;
        }

        public double getMass() {
            return mass;
        }
    }
}
