import java.util.ArrayList;
import java.util.HashMap;

public class SWSystemData {

    public static HashMap<String, ArrayList<SWSystem>> getAllSystems() {

        HashMap<String, ArrayList<SWSystem>> map = new HashMap<>();

        ArrayList<SWSystem> webList = new ArrayList<>();
        webList.add(createECommercePlatform());
        webList.add(createBankingPortal());
        map.put("Web", webList);

        ArrayList<SWSystem> mobileList = new ArrayList<>();
        mobileList.add(createHealthApp());
        map.put("Mobile", mobileList);

        return map;
    }

    private static SWSystem createECommercePlatform() {

        SWSystem s = new SWSystem("ShopSphere", "Web", "3.2.1");

        QualityDimension func = new QualityDimension("Functional Suitability", "QC.FS", 25);
        func.addCriterion(new Criterion("Functional Completeness Ratio", 50, "higher", 0, 100, "%"));
        func.addCriterion(new Criterion("Functional Correctness Ratio", 50, "higher", 0, 100, "%"));
        s.addDimension(func);

        QualityDimension rel = new QualityDimension("Reliability", "QC.RE", 25);
        rel.addCriterion(new Criterion("Availability Ratio", 50, "higher", 95, 100, "%"));
        rel.addCriterion(new Criterion("Defect Density", 50, "lower", 0, 20, "defect/KLOC"));
        s.addDimension(rel);

        QualityDimension perf = new QualityDimension("Performance Efficiency", "QC.PE", 25);
        perf.addCriterion(new Criterion("Response Time", 50, "lower", 0, 500, "ms"));
        perf.addCriterion(new Criterion("CPU Utilisation Ratio", 50, "lower", 0, 100, "%"));
        s.addDimension(perf);

        QualityDimension maint = new QualityDimension("Maintainability", "QC.MA", 25);
        maint.addCriterion(new Criterion("Test Coverage Ratio", 50, "higher", 0, 100, "%"));
        maint.addCriterion(new Criterion("Cyclomatic Complexity", 50, "lower", 0, 20, "score"));
        s.addDimension(maint);

        return s;
    }

    private static SWSystem createBankingPortal() {

        SWSystem s = new SWSystem("SafeBank", "Web", "2.0.0");

        QualityDimension func = new QualityDimension("Functional Suitability", "QC.FS", 25);
        func.addCriterion(new Criterion("Functional Completeness Ratio", 50, "higher", 0, 100, "%"));
        func.addCriterion(new Criterion("Functional Correctness Ratio", 50, "higher", 0, 100, "%"));
        s.addDimension(func);

        return s;
    }

    private static SWSystem createHealthApp() {

        SWSystem s = new SWSystem("HealthTrack", "Mobile", "1.5.0");

        QualityDimension perf = new QualityDimension("Performance Efficiency", "QC.PE", 25);
        perf.addCriterion(new Criterion("Response Time", 50, "lower", 0, 500, "ms"));
        s.addDimension(perf);

        return s;
    }
}
