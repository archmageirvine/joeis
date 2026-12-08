package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests against literal lattice evolution.
 * @author Gregory Morse
 */
public class OddRuleLatticeSequenceTest extends TestCase {

  private static void toggle(final Set<Long> cells, final long p) {
    if (!cells.add(p)) {
      cells.remove(p);
    }
  }

  private static void check(final Lattice lattice, final boolean triangular, final boolean center) {
    final Sequence seq = new OddRuleLatticeSequence(triangular, center);
    Set<Long> cells = Set.of(lattice.origin());
    for (int n = 0; n <= 64; ++n) {
      assertEquals("generation " + n, Z.valueOf(cells.size()), seq.next());
      final Set<Long> next = new HashSet<>();
      for (final long p : cells) {
        for (final long q : lattice.neighbours(p)) {
          toggle(next, q);
        }
        if (center) {
          toggle(next, p);
        }
      }
      cells = next;
    }
  }

  public void testLattices() {
    check(Lattices.HEXAGONAL, false, false);
    check(Lattices.HEXAGONAL, false, true);
    check(Lattices.HONEYCOMB, true, false);
    check(Lattices.HONEYCOMB, true, true);
  }
}
