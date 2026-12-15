package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the unweighted specialization and the one-block diagonal.
 * @author Gregory Morse
 */
public class LargestBlockPartitionTriangleTest extends TestCase {

  public void testBell() {
    final Sequence seq = new LargestBlockPartitionTriangle(1, 1, 0);
    for (int n = 1; n <= 20; ++n) {
      Z sum = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        sum = sum.add(seq.next());
      }
      assertEquals(Functions.BELL.z(n), sum);
    }
  }

  public void testDiagonal() {
    final Sequence seq = new LargestBlockPartitionTriangle(1, -2, -1);
    for (int n = 1; n <= 20; ++n) {
      for (int k = 1; k < n; ++k) {
        seq.next();
      }
      assertEquals(Functions.FACTORIAL.z(n), seq.next());
    }
  }
}
