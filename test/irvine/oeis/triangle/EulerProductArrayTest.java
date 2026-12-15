package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare Euler products with partition and geometric coefficients.
 * @author Gregory Morse
 */
public class EulerProductArrayTest extends TestCase {

  public void testPartitions() {
    final EulerProductArray t = new EulerProductArray(0, (k, j, r) -> Z.ONE);
    for (int n = 0; n <= 50; ++n) {
      assertEquals(Functions.PARTITIONS.z(n), t.matrixElement(n, 0));
    }
  }

  public void testGeometric() {
    final EulerProductArray t = new EulerProductArray(1, (k, j, r) -> j == 1 ? Z.valueOf(k).pow(r) : Z.ZERO);
    for (int d = 0; d < 15; ++d) {
      for (int n = 0; n <= d; ++n) {
        assertEquals(Z.valueOf(d + 1 - n).pow(n), t.next());
      }
    }
  }
}
