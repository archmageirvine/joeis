package irvine.oeis.triangle;

import irvine.math.q.Q;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for arrays of exponential generating functions.
 * @author Gregory Morse
 */
public class ExponentialSeriesArrayTest extends TestCase {

  public void testAntidiagonalOrderAndOffset() {
    final ExponentialSeriesArray seq = new ExponentialSeriesArray(1, 1, 2, "exp(K*x)");
    assertEquals(1, seq.getOffset());
    for (int d = 0; d < 7; ++d) {
      for (int i = 0; i <= d; ++i) {
        assertEquals(Z.valueOf(2 + d - i).pow(1 + i), seq.next());
      }
    }
  }

  public void testFormalExponentialAndLogarithm() {
    final ExponentialSeriesArray exponential = new ExponentialSeriesArray(0, 0, 0,
      k -> ExponentialSeriesArray.exp(n -> n == 1 ? new Q(k) : Q.ZERO));
    final ExponentialSeriesArray logarithm = new ExponentialSeriesArray(0, 0, 0,
      k -> ExponentialSeriesArray.log1p(n -> n == 1 ? new Q(k) : Q.ZERO));
    assertEquals(Z.valueOf(81), exponential.matrixElement(4, 3));
    assertEquals(Z.valueOf(-486), logarithm.matrixElement(4, 3));
  }

  public void testChecksIntegrality() {
    final ExponentialSeriesArray seq = new ExponentialSeriesArray(0, 0, 0, "x/2");
    try {
      seq.matrixElement(1, 0);
      fail();
    } catch (final ArithmeticException expected) {
      assertEquals("Nonintegral exponential generating function coefficient", expected.getMessage());
    }
  }
}
