package experiment.manual;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.math.Fraction;

public class FractionManualTestDriver {

    private static final class TestCase {
        private final String name;
        private final String expected;
        private final String actual;

        private TestCase(final String name, final String expected, final String actual) {
            this.name = name;
            this.expected = expected;
            this.actual = actual;
        }

        private boolean passed() {
            return expected.equals(actual);
        }
    }

    private static List<TestCase> buildCases() {
        final List<TestCase> cases = new ArrayList<TestCase>();

        cases.add(new TestCase(
            "getFraction(String) should parse mixed numbers",
            "7/2",
            Fraction.getFraction("3 1/2").toString()
        ));

        cases.add(new TestCase(
            "multiplyBy(Fraction) should return a reduced product",
            "3/5",
            Fraction.getFraction(2, 3).multiplyBy(Fraction.getFraction(9, 10)).toString()
        ));

        cases.add(new TestCase(
            "reduce() should simplify fractions with a common divisor",
            "2/3",
            Fraction.getFraction(8, 12).reduce().toString()
        ));

        cases.add(new TestCase(
            "reduce() should simplify negative fractions while preserving the sign",
            "-2/3",
            Fraction.getFraction(-6, 9).reduce().toString()
        ));

        return cases;
    }

    public static void main(final String[] args) {
        final List<TestCase> cases = buildCases();
        int failures = 0;

        System.out.println("Manual unit test driver for org.apache.commons.lang3.math.Fraction");
        System.out.println("========================================================================");
        for (int index = 0; index < cases.size(); index++) {
            final TestCase testCase = cases.get(index);
            if (!testCase.passed()) {
                failures++;
            }
            System.out.println("[" + (index + 1) + "] " + testCase.name);
            System.out.println("    expected: " + testCase.expected);
            System.out.println("    actual  : " + testCase.actual);
            System.out.println("    result  : " + (testCase.passed() ? "PASS" : "FAIL"));
        }
        System.out.println("========================================================================");
        System.out.println("Total: " + cases.size() + ", Passed: " + (cases.size() - failures) + ", Failed: " + failures);

        if (failures > 0) {
            System.exit(1);
        }
    }
}
