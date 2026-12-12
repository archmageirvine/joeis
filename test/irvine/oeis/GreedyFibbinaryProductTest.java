package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a132.A132781;
import irvine.oeis.a132.A132782;
import irvine.oeis.a266.A266121;
import irvine.oeis.a269.A269361;
import irvine.oeis.a269.A269363;
import junit.framework.TestCase;

/**
 * Compare the product jumps with the literal least-unused rule.
 * @author Gregory Morse
 */
public class GreedyFibbinaryProductTest extends TestCase {

  private void compare(final Sequence sequence, final long seed, final int offset) {
    final Set<Long> used = new HashSet<>();
    long previous = seed;
    used.add(previous);
    assertEquals(Z.valueOf(previous), sequence.next());
    for (int j = 0; j < 340; ++j) {
      long k = 1;
      while (used.contains(k) || Long.toBinaryString(k * previous + offset).contains("11")) {
        ++k;
      }
      assertEquals(Z.valueOf(k), sequence.next());
      assertTrue(used.add(k));
      previous = k;
    }
  }

  public void testGreedyProduct() {
    compare(new A266121(), 1, 1);
    compare(new A269361(), 1, 0);
    compare(new A269363(), 3, 0);
    compare(new GreedyFibbinaryProduct((1L << 46) + 1, 0), (1L << 46) + 1, 0);
  }

  public void testComplement() {
    final Sequence a = new A132781();
    final Sequence b = new A132782();
    Z u = a.next();
    Z v = b.next();
    for (int n = 0; n < 400; ++n) {
      if (u.compareTo(v) < 0) {
        assertEquals(Z.valueOf(n), u);
        u = a.next();
      } else {
        assertEquals(Z.valueOf(n), v);
        v = b.next();
      }
    }
  }
}
