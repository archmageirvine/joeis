package irvine.math.partition;

import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks subset statistics with repetitions and the empty subset.
 * @author Gregory Morse
 */
public class PrimeIndexSubsetsTest extends TestCase {

  public void testEmptyAndRepeated() {
    final PrimeIndexSubsets empty = new PrimeIndexSubsets(Z.ONE);
    assertEquals(Z.ONE, empty.count(Statistic.SUM));
    assertEquals(Z.ONE, empty.count(Statistic.PRODUCT));
    assertEquals(Z.ZERO, empty.count(Statistic.AVERAGE));
    assertEquals(Z.ZERO, empty.count(Statistic.GCD));
    final PrimeIndexSubsets repeated = new PrimeIndexSubsets(Z.valueOf(12));
    // The parts are 1,1,2. Only the sum 2 has two distinct representations.
    assertEquals(Z.SIX, repeated.submultisets());
    assertEquals(Z.FIVE, repeated.count(Statistic.SUM));
    assertEquals(Z.TWO, repeated.count(Statistic.PRODUCT));
    assertEquals(Z.FOUR, repeated.count(Statistic.AVERAGE));
    assertEquals(Z.TWO, repeated.count(Statistic.INTEGER_AVERAGE));
    assertEquals(Z.TWO, repeated.count(Statistic.GCD));
    assertEquals(Z.TWO, repeated.count(Statistic.LCM));
    assertTrue(repeated.uniqueNonsingletonSums());
  }

  public void testMissingSums() {
    // Heinz number 15 has parts 2,3 and subset sums 0,2,3,5.
    final PrimeIndexSubsets sparse = new PrimeIndexSubsets(Z.valueOf(15));
    assertEquals(Z.FIVE, sparse.weight());
    assertEquals(Z.ONE, sparse.leastMissing());
    assertEquals(Z.FOUR, sparse.greatestMissing());
    assertEquals(Z.ZERO, new PrimeIndexSubsets(Z.valueOf(12)).greatestMissing());
  }
}
