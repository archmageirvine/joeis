package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a287.A287325;
import irvine.oeis.a291.A291137;
import irvine.oeis.a292.A292159;
import irvine.oeis.a292.A292160;
import irvine.oeis.a297.A297331;
import junit.framework.TestCase;

/**
 * Test selected columns of generating function arrays.
 * @author Gregory Morse
 */
public class ColumnExpansionTest extends TestCase {

  public void testTheta() {
    final A287325 signed = new A287325();
    final A297331 even = new A297331();
    for (int n = 1; n <= 10; ++n) {
      assertEquals(Z.valueOf((n & 1) == 0 ? 2 : -2), signed.matrixElement(n * n, 0));
      assertEquals(Z.TWO, even.matrixElement(2 * n * n, 1));
    }
  }

  public void testCyclotomic() {
    final A291137 a = new A291137();
    for (int n = 0; n < 20; ++n) {
      assertEquals(Z.valueOf(n % 3 == 0 ? 1 : n % 3 == 1 ? -1 : 0), a.matrixElement(n, 3));
    }
  }

  public void testPochhammer() {
    final A292159 re = new A292159();
    final A292160 im = new A292160();
    for (int k = 0; k < 10; ++k) {
      assertEquals(Z.valueOf(-k * k), re.matrixElement(1, k));
      assertEquals(Z.valueOf(k * k * k - k), im.matrixElement(3, k));
    }
  }
}
