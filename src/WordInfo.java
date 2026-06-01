import java.util.TreeSet;

class WordInfo {
    private int frequency;
    private TreeSet<Integer> lineNumbers;

    public WordInfo() {
        this.frequency = 0;
        this.lineNumbers = new TreeSet<>();
    }

    public void addOccurrence(int lineNumber) {
        this.frequency++;
        this.lineNumbers.add(lineNumber);
    }

    public int getFrequency() {
        return frequency;
    }

    public TreeSet<Integer> getLineNumbers() {
        return lineNumbers;
    }

    @Override
    public String toString() {
        return "Frequency: " + frequency + ", Lines: " + lineNumbers;
    }
}