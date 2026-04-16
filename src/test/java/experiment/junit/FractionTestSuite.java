package experiment.junit;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    FractionParsingAndReductionTest.class,
    FractionOperationTest.class
})
public class FractionTestSuite {
}
