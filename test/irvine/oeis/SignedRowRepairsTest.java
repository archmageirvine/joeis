package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a110.A110246;
import irvine.oeis.a118.A118230;
import irvine.oeis.a350.A350310;
import junit.framework.TestCase;

/**
 * Tests for offsets, padding, and the alternating Durfee sum.
 * @author Gregory Morse
 */
public class SignedRowRepairsTest extends TestCase {

  public void testCoprimeInverseIdentity() {
    final Sequence seq = new A118230();
    final Z[] row = new Z[36];
    for (int n = 1; n < row.length; ++n) {
      row[n] = seq.next();
      Z sum = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        if (Functions.GCD.l(n + 1, k) == 1) {
          sum = sum.add(row[k]);
        }
      }
      assertEquals(n == 3 ? Z.ONE : Z.ZERO, sum);
    }
  }

  public void testPadding() {
    final Sequence seq = new A110246();
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
  }

  public void testDurfeeSquareSign() {
    final Sequence seq = new A350310();
    for (final int value : new int[] {1, -1, -2, -2, -1, 0}) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }
}
