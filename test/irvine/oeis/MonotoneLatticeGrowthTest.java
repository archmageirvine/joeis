package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.LongPredicate;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import junit.framework.TestCase;

/**
 * Compare the retained contact counters with a literal full-grid recount.
 * @author Gregory Morse
 */
public class MonotoneLatticeGrowthTest extends TestCase {

  private static void check(final Lattice lattice, final int low, final int high, final LongPredicate domain,
                            final int steps, final long... seeds) {
    final MonotoneLatticeGrowth growth = new MonotoneLatticeGrowth(lattice, low, high, domain, seeds);
    final Set<Long> live = new HashSet<>();
    for (final long p : seeds) {
      live.add(p);
    }
    Set<Long> born = new HashSet<>(live);
    for (int n = 0; n < steps; ++n) {
      final Set<Long> found = new HashSet<>();
      for (final long p : growth.frontier()) {
        assertTrue(found.add(p));
      }
      assertEquals("birth generation " + n, born, found);
      assertEquals(born.stream().filter(p -> lattice.ordinate(p, 1) == 0).count(),
        growth.size(p -> lattice.ordinate(p, 1) == 0));
      final Map<Long, Integer> counts = new HashMap<>();
      for (final long p : live) {
        for (final long q : lattice.neighbours(p)) {
          if (domain.test(q) && !live.contains(q)) {
            counts.merge(q, 1, Integer::sum);
          }
        }
      }
      born = new HashSet<>();
      for (final Map.Entry<Long, Integer> e : counts.entrySet()) {
        if (e.getValue() >= low && e.getValue() <= high) {
          born.add(e.getKey());
        }
      }
      live.addAll(born);
      growth.advance();
    }
  }

  public void testMonotoneLattices() {
    final Lattice honeycomb = Lattices.HONEYCOMB;
    check(honeycomb, 1, 1, p -> true, 28, honeycomb.origin());
    check(honeycomb, 1, 1, p -> true, 28, honeycomb.origin(), honeycomb.toPoint(2, 0), honeycomb.toPoint(1, -1));
    final Lattice hex = Lattices.HEXAGONAL;
    check(hex, 1, 1, p -> true, 28, hex.origin());
    check(hex, 2, 2, p -> true, 28, hex.origin(), hex.toPoint(2, 0));
    check(hex, 1, 1, p -> {
      final long x = hex.ordinate(p, 0);
      final long y = hex.ordinate(p, 1);
      return 0 <= y && y <= x && x <= 20;
    }, 28, hex.origin());
    final Lattice moore = Lattices.Z2Q;
    check(moore, 1, 1, p -> true, 26, moore.origin());
    check(moore, 2, 2, p -> true, 26, moore.origin(), moore.toPoint(1, 0));
    check(moore, 1, 2, p -> true, 26, moore.origin());
    check(Lattices.FCC, 1, 1, p -> true, 18, Lattices.FCC.origin());
  }
}
