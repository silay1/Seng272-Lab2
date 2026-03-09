import java.util.ArrayList;

public class QualityDimension {

    private String name;
    private String isoCode;
    private double weight;

    private ArrayList<Criterion> criteria = new ArrayList<>();

    public QualityDimension(String name, String isoCode, double weight) {
        this.name = name;
        this.isoCode = isoCode;
        this.weight = weight;
    }

    public void addCriterion(Criterion c) {
        criteria.add(c);
    }

    public double calculateDimensionScore() {

        double total = 0;
        double weightSum = 0;

        for(Criterion c : criteria) {
            total += c.calculateScore() * c.getWeight();
            weightSum += c.getWeight();
        }

        return total / weightSum;
    }

    public ArrayList<Criterion> getCriteria() {
        return criteria;
    }

    public String getName() {
        return name;
    }

    public String getIsoCode() {
        return isoCode;
    }

    public double getWeight() {
        return weight;
    }
}