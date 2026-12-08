package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests exact Fourier extraction against direct margin enumeration.
 * @author Gregory Morse
 */
public class FixedWidthMarginMatrixTest extends TestCase {

  public void testFiveColumns() {
    for (int cap = 2; cap <= 5; ++cap) {
      final Sequence seq = new FixedWidthMarginMatrix(0, 5, cap, 1, 5, 1);
      assertEquals(Z.ONE, seq.next());
      for (int n = 1; n <= 5; ++n) {
        assertEquals(UniformMarginMatrix.count(n, 5, 5, n, cap), seq.next());
      }
    }
  }

  public void testScaledAndComplementedMargins() {
    final Sequence seq = new FixedWidthMarginMatrix(1, 3, 2, 3, 5, 5);
    for (int n = 1; n <= 4; ++n) {
      assertEquals(UniformMarginMatrix.count(3 * n, 3, 5, 5 * n, 2), seq.next());
    }
  }

  public void testTwoColumns() {
    final Sequence seq = new FixedWidthMarginMatrix(1, 2, 1, 2, 1, 1);
    for (int n = 1; n <= 25; ++n) {
      assertEquals(Binomial.binomial(2L * n, n), seq.next());
    }
  }
}
