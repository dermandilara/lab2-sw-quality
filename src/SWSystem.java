import java.util.ArrayList;

public class SWSystem {

    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions;

    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
        this.dimensions = new ArrayList<>();
    }

    public void addDimension(QualityDimension d) {
        dimensions.add(d);
    }

    public ArrayList<QualityDimension> getDimensions() {
        return dimensions;
    }

    public double calculateOverallScore() {
        double sum = 0;
        double totalWeight = 0;

        for (QualityDimension d : dimensions) {
            double score = d.calculateDimensionScore();
            sum += score * d.getWeight();
            totalWeight += d.getWeight();
        }

        return sum / totalWeight;
    }

    public QualityDimension findWeakestDimension() {
        QualityDimension weakest = null;
        double minScore = Double.MAX_VALUE;

        for (QualityDimension d : dimensions) {
            double score = d.calculateDimensionScore();
            if (score < minScore) {
                minScore = score;
                weakest = d;
            }
        }

        return weakest;
    }

    public void printReport() {
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + name + " v" + version + " (" + category + ")");

        for (QualityDimension d : dimensions) {
            System.out.println();
            System.out.println(d.getName() + " [" + d.getIsoCode() + "] (Weight: " + d.getWeight());

            for (Criterion c : d.getCriteria()) {
                double score = c.calculateScore();
                System.out.println(c.getName() + ": " + c.getMeasuredValue() + " " + c.getUnit() +
                        " Score: " + score + " (" + (c.getDirection().equals("higher") ? "Higher is better" : "Lower is better") + ")");
            }

            double dimScore = d.calculateDimensionScore();
            System.out.println("Dimension Score: " + dimScore + "/5 [" + d.getQualityLabel(dimScore) + "]");
        }

        double overall = calculateOverallScore();

        System.out.println();
        System.out.println("OVERALL QUALITY SCORE: " + overall + "/5");

        QualityDimension weakest = findWeakestDimension();
        double weakScore = weakest.calculateDimensionScore();
        double gap = 5.0 - weakScore;

        System.out.println();
        System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
        System.out.println("Weakest Characteristic : " + weakest.getName() + " [" + weakest.getIsoCode() + "]");
        System.out.println("Score: " + weakScore + "/5  |  Gap: " + gap);
        System.out.println("Level: " + weakest.getQualityLabel(weakScore));
    }
}
