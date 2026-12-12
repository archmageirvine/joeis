package irvine.oeis.a193;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Verify the polynomial substitution using explicit rows of A193738.
 * @author Gregory Morse
 */
public class A193740Test extends TestCase {

  public void testFusion() {
    final A193738 p = new A193738();
    final A193740 fusion = new A193740();
    final A193741 reverse = new A193741();
    final Z[][] rows = new Z[16][];
    for (int n = 0; n < rows.length; ++n) {
      rows[n] = new Z[n + 1];
      for (int k = 0; k <= n; ++k) {
        rows[n][k] = p.next();
      }
    }
    assertEquals(Z.ONE, fusion.next());
    assertEquals(Z.ONE, reverse.next());
    for (int n = 1; n < rows.length; ++n) {
      final Z[] term = new Z[n + 1];
      Arrays.fill(term, Z.ZERO);
      for (int k = 0; k < n; ++k) {
        final Z[] q = rows[k + 1];
        for (int j = 0; j < q.length; ++j) {
          term[n - k - 1 + j] = term[n - k - 1 + j].add(rows[n - 1][n - k - 1].multiply(q[j]));
        }
      }
      for (int j = 0; j <= n; ++j) {
        assertEquals(term[j], fusion.next());
        assertEquals(term[n - j], reverse.next());
      }
    }
  }
}
