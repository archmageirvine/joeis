package irvine.oeis.cons;

import junit.framework.Test;
import junit.framework.TestSuite;

/**
 * Test class for all tests in this directory.
 * @author Sean A. Irvine
 */
public class AllTests extends TestSuite {

  public static Test suite() {
    final TestSuite suite = new TestSuite();
    suite.addTestSuite(DyadicHarmonicSumTest.class);
    suite.addTestSuite(CentroidPhiloTest.class);
    suite.addTestSuite(PrimeRationalSumTest.class);
    suite.addTestSuite(ContinuedFractionOfSqrtSequenceTest.class);
    return suite;
  }

  public static void main(final String[] args) {
    junit.textui.TestRunner.run(suite());
  }
}
