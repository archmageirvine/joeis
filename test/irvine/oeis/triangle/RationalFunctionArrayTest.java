package irvine.oeis.triangle;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for rational column generating functions.
 * @author Gregory Morse
 */
public class RationalFunctionArrayTest extends TestCase {

  public void testGeometricColumns() {
    final RationalFunctionArray seq = new RationalFunctionArray(1, 0, 1, "1/(1-K*x)");
    assertEquals(1, seq.getOffset());
    for (int d = 0; d < 8; ++d) {
      for (int n = 0; n <= d; ++n) {
        assertEquals(Z.valueOf(d - n + 1).pow(n), seq.next());
      }
    }
  }

  public void testColumnDependentExponent() {
    final RationalFunctionArray seq = new RationalFunctionArray(0, 0, 1, "1/((1+x)^K+x^K)");
    assertEquals(Z.valueOf(-8), seq.matrixElement(3, 1));
    assertEquals(Z.valueOf(-4), seq.matrixElement(4, 2));
  }
}
