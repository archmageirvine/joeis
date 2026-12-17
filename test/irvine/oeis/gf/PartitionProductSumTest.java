package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000041;
import irvine.oeis.gf.PartitionProductSum.Factor;
import junit.framework.TestCase;

/**
 * Check the Durfee square decomposition of ordinary partitions.
 * @author Gregory Morse
 */
public class PartitionProductSumTest extends TestCase {

  public void testDurfee() {
    final Sequence p = new A000041();
    final Sequence seq = new PartitionProductSum(Factor.UNRESTRICTED, j -> 2, k -> (long) k * k, k -> k, k -> Z.ONE);
    for (int n = 0; n <= 200; ++n) {
      assertEquals(p.next(), seq.next());
    }
  }
}
