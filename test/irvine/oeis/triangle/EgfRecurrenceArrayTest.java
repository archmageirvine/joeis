package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for integer recurrences of exponential and logarithmic columns.
 * @author Gregory Morse
 */
public class EgfRecurrenceArrayTest extends TestCase {

  public void testGeometricColumns() {
    final EgfExponentialArray seq = new EgfExponentialArray(0, 0, 0, (n, k) -> Functions.FACTORIAL.z(n - 1).multiply(k));
    for (int n = 0; n <= 9; ++n) {
      assertEquals(Functions.FACTORIAL.z(n + 2).divide2(), seq.matrixElement(n, 3));
    }
  }

  public void testSignedBlockWeights() {
    final EgfExponentialArray seq = new EgfExponentialArray(0, 0, 0, (n, k) -> n <= k ? Z.ZERO : Z.NEG_ONE);
    assertEquals(Z.ONE, seq.matrixElement(0, 1));
    assertEquals(Z.ZERO, seq.matrixElement(1, 1));
    assertEquals(Z.NEG_ONE, seq.matrixElement(2, 1));
    assertEquals(Z.TWO, seq.matrixElement(4, 1));
    assertEquals(Z.NEG_ONE, seq.matrixElement(4, 2));
  }

  public void testLogarithm() {
    final EgfLogarithmArray seq = new EgfLogarithmArray(0, 0, 0, (n, k) -> n == 1 ? Z.valueOf(k) : Z.ZERO);
    assertEquals(Z.ZERO, seq.matrixElement(0, 3));
    for (int n = 1; n <= 9; ++n) {
      assertEquals(Functions.FACTORIAL.z(n - 1).multiply(Z.valueOf(-3).pow(n)).negate(), seq.matrixElement(n, 3));
    }
  }
}
