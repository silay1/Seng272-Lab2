import java.util.ArrayList;

public class SWSystem {

    private String name;
    private String category;
    private String version;

    private ArrayList<QualityDimension> dimensions = new ArrayList<>();

    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
    }

    public void addDimension(QualityDimension d) {
        dimensions.add(d);
    }

    public double calculateOverallScore() {

        double total = 0;
        double weightSum = 0;

        for(QualityDimension d : dimensions) {
            total += d.calculateDimensionScore() * d.getWeight();
            weightSum += d.getWeight();
        }

        return total / weightSum;
    }

    public QualityDimension findWeakestDimension() {

        QualityDimension weakest = null;
        double minScore = 999;

        for(QualityDimension d : dimensions) {
            double score = d.calculateDimensionScore();

            if(score < minScore) {
                minScore = score;
                weakest = d;
            }
        }

        return weakest;
    }

    public void printReport() {

        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + name + " v" + version + " (" + category + ")");
        System.out.println("========================================");

        for(QualityDimension d : dimensions) {

            System.out.println("--- " + d.getName() + " [" + d.getIsoCode() + "] (Weight: " + d.getWeight() + ") ---");

            for(Criterion c : d.getCriteria()) {

                double score = c.calculateScore();

                System.out.println(
                        c.getName() + ": " +
                        c.getMeasuredValue() + " " + c.getUnit() +
                        " -> Score: " + score +
                        " (" + c.getDirection() + " is better)"
                );
            }

            double dimScore = d.calculateDimensionScore();

            System.out.println(">> Dimension Score: " + dimScore + "/5");
        }

        double overall = calculateOverallScore();

        System.out.println("========================================");
        System.out.println("OVERALL QUALITY SCORE: " + overall + "/5");
        System.out.println("========================================");

        QualityDimension weakest = findWeakestDimension();

        System.out.println("Weakest Characteristic : " + weakest.getName());
        System.out.println("Score: " + weakest.calculateDimensionScore());
    }

    public ArrayList<QualityDimension> getDimensions() {
        return dimensions;
    }
}