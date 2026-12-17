package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000041;
import junit.framework.TestCase;

/**
 * Test the shifted products.
 * @author Gregory Morse
 */
public class ShiftedPartitionProductTest extends TestCase {

  public void testPartitions() {
    final Sequence p = new A000041();
    final Sequence seq = new ShiftedPartitionProduct(0, -1);
    final Sequence zero = new ShiftedPartitionProduct(1, 1);
    assertEquals(Z.ONE, zero.next());
    for (int n = 0; n < 50; ++n) {
      assertEquals(p.next(), seq.next());
      assertEquals(Z.ZERO, zero.next());
    }
  }
}
