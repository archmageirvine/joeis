package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for rational trees.
 * @author Gregory Morse
 */
public class RationalTreeSequenceTest extends TestCase {

  private static int generation(int p, int q, final int up, final int down, final boolean reverse) {
    int g = 1;
    while (p != q) {
      if (p > q) {
        p -= q;
        g += up;
      } else {
        q -= p;
        if (reverse) {
          final int t = p;
          p = q;
          q = t;
        }
        g += down;
      }
    }
    return g;
  }

  private static void checkWeighted(final int up, final int down, final boolean reverse, final boolean signed) {
    final Comparator<Q> order = signed || reverse ? Comparator.naturalOrder() : Comparator.reverseOrder();
    final Sequence num = new RationalTreeSequence(Q::num, up, down, reverse, signed, order);
    final Sequence den = new RationalTreeSequence(Q::den, up, down, reverse, signed, order);
    if (signed) {
      assertEquals(Z.ZERO, num.next());
      assertEquals(Z.ONE, den.next());
    }
    for (int g = 1; g <= 7; ++g) {
      final List<Q> row = new ArrayList<>();
      // Each edge at most doubles p+q, so this covers every row through g=7.
      for (int p = 1; p < 128; ++p) {
        for (int q = 1; p + q <= 128; ++q) {
          final Q x = new Q(p, q);
          if (x.num().intValueExact() == p && x.den().intValueExact() == q && generation(p, q, up, down, reverse) == g) {
            row.add(x);
            if (signed) {
              row.add(x.reciprocal().negate());
            }
          }
        }
      }
      row.sort(order);
      for (final Q x : row) {
        assertEquals(x.num(), num.next());
        assertEquals(x.den(), den.next());
      }
    }
  }

  public void testWeighted() {
    checkWeighted(1, 2, false, false);
    checkWeighted(1, 5, false, false);
    checkWeighted(2, 1, true, false);
    checkWeighted(1, 2, false, true);
  }
}
