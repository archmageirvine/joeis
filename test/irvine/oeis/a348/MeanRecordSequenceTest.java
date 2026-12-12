package irvine.oeis.a348;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.DivisorMeanPartitions;
import irvine.oeis.DivisorMeanPartitions.Mean;
import junit.framework.TestCase;

/**
 * Checks the smaller-block and modular projection reductions.
 * @author Gregory Morse
 */
public class MeanRecordSequenceTest extends TestCase {

  private static void check(final int n) {
    final long[] d = ZUtils.toLong(Jaguar.factor(n).divisorsSorted());
    final long sum = Arrays.stream(d).sum();
    final Z exact = A348719.count(d, sum, false);
    assertEquals("n=" + n, DivisorMeanPartitions.bisections(n, Mean.ARITHMETIC), exact);
    assertTrue(A348719.count(d, sum, true).compareTo(exact) >= 0);
  }

  public void testCongruences() {
    for (int n = 1; n <= 200; ++n) {
      check(n);
    }
    for (final int n : new int[] {2520, 3780, 4320, 5040, 27720}) {
      check(n);
    }
  }
}
