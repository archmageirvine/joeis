package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a228.A228058;
import junit.framework.TestCase;

/**
 * Check the sparse divisor transforms against direct small factorizations.
 * @author Gregory Morse
 */
public class EulerDivisorFollowthroughTest extends TestCase {

  private boolean squarefree(final long n) {
    for (long d = 2; d * d <= n; ++d) {
      if (n % (d * d) == 0) {
        return false;
      }
    }
    return true;
  }

  public void testDivisorSums() {
    final Sequence n = new A228058();
    final Sequence unitary = new A389198();
    final Sequence squarefree = new A389164();
    final Sequence average = new A389163();
    for (int k = 0; k < 60; ++k) {
      final Z value = n.next();
      final long v = value.longValueExact();
      long s = 0;
      long u = 0;
      for (long d = 1; d <= v; ++d) {
        if (v % d == 0) {
          if (squarefree(d)) {
            s += d;
          }
          if (Z.valueOf(d).gcd(Z.valueOf(v / d)).isOne()) {
            u += d;
          }
        }
      }
      assertEquals(Z.valueOf(s), squarefree.next());
      assertEquals(Z.valueOf(u), unitary.next());
      assertEquals(Z.valueOf((s + u) / 2), average.next());
    }
  }

  public void testComplementaryParts() {
    final Sequence n = new A228058();
    final Sequence even = new A389160();
    final Sequence odd = new A389161();
    final Sequence core = new A389165();
    final Sequence square = new A389166();
    for (int k = 0; k < 100; ++k) {
      final Z value = n.next();
      final Z a = even.next();
      final Z b = odd.next();
      assertTrue(a.isSquare());
      assertTrue(a.gcd(b).isOne());
      assertEquals(value, a.multiply(b));
      final Z q = square.next();
      assertTrue(q.isSquare());
      assertEquals(value, q.multiply(core.next()));
    }
  }
}
