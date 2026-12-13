package irvine.oeis.a054;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a007.A007305;
import irvine.oeis.a020.A020652;
import irvine.oeis.a020.A020653;
import irvine.oeis.a038.A038566;
import irvine.oeis.a038.A038567;
import irvine.oeis.a047.A047679;
import irvine.oeis.a237.A237056;
import irvine.oeis.a237.A237058;
import irvine.oeis.a328.A328618;
import irvine.oeis.a328.A328619;
import junit.framework.TestCase;

/**
 * Tests direct inverse-permutation calculations against their forward maps.
 * @author Gregory Morse
 */
public class StructuralInverseTest extends TestCase {

  private static void checkTree(final Sequence rank, final boolean right, final Sequence num, final Sequence den) {
    final Sequence sn = new A007305().skip(2);
    final Sequence sd = new A047679();
    final List<Q> seen = new ArrayList<>();
    for (int j = 0; j < 256; ++j) {
      final Q q = new Q(sn.next(), sd.next());
      if (!right || q.compareTo(Q.ONE) >= 0) {
        final int r = rank.next().intValueExact();
        while (seen.size() < r) {
          seen.add(new Q(num.next(), den.next()));
        }
        assertEquals(q, seen.get(r - 1));
      }
    }
  }

  public void testSternBrocot() {
    checkTree(new A054426(), false, new A020652(), new A020653());
    checkTree(new A054428(), true, new A038567(), new A038566());
  }

  public void testPrimePowerInverse() {
    final A328618 f = new A328618();
    final A328619 g = new A328619();
    for (final int p : new int[] {2, 3, 5, 7, 11}) {
      for (int e = 0; e < 3 * p; ++e) {
        final Z n = Z.valueOf(p).pow(e);
        assertEquals(n, g.a(f.a(n)));
        assertEquals(n, f.a(g.a(n)));
      }
    }
  }

  public void testLudicInterleave() {
    final Sequence forward = new A237056();
    final Sequence inverse = new A237058();
    final List<Z> positions = new ArrayList<>();
    for (int j = 1; j <= 100; ++j) {
      final int n = forward.next().intValueExact();
      while (positions.size() < n) {
        positions.add(inverse.next());
      }
      assertEquals(Z.valueOf(j), positions.get(n - 1));
    }
  }
}
