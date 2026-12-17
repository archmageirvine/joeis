package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartMultiplicityLimitsTest extends TestCase {

  public void testDivisorLimit() {
    final Sequence seq = new PartMultiplicityLimits(Functions.SIGMA0::z, false, false);
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 24; ++n) {
      assertEquals(IntegerPartition.count(n, p -> {
        int count = 0;
        int prev = 0;
        for (final int v : p) {
          count = v == prev ? count + 1 : 1;
          if (count > Functions.SIGMA0.i(v)) {
            return false;
          }
          prev = v;
        }
        return true;
      }), seq.next());
    }
  }
}
