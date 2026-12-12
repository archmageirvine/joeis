package irvine.oeis.a135;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the triangular matrix and its even and odd power columns.
 * @author Gregory Morse
 */
public class A135880Test extends TestCase {

  public void testColumnIdentities() {
    final A135880 p = new A135880();
    final A135885 q = new A135885();
    final A135894 r = new A135894();
    final int max = 10;
    Z[] column = new Z[max + 1];
    for (int n = 0; n <= max; ++n) {
      column[n] = p.get(n, 0);
    }
    // Advance the literal first column of P^e by matrix multiplication.
    for (int e = 1; e <= 2 * max + 2; ++e) {
      final int k = (e - 1) / 2;
      for (int n = k; n <= max; ++n) {
        assertEquals(column[n - k], ((e & 1) == 1 ? r : q).get(n, k));
      }
      final Z[] next = new Z[max + 1];
      for (int n = 0; n <= max; ++n) {
        Z value = Z.ZERO;
        for (int j = 0; j <= n; ++j) {
          value = value.add(p.get(n, j).multiply(column[j]));
        }
        next[n] = value;
      }
      column = next;
    }
    for (int n = 0; n < max; ++n) {
      assertEquals(p.get(n + 1, 0), q.get(n, 0));
    }
  }
}
