package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.PenroseLattice;
import irvine.math.z.Z;
import irvine.oeis.a302.A302841;
import irvine.oeis.a302.A302842;
import junit.framework.TestCase;

/**
 * Check the two Penrose roots, including edges crossing the cache blocks.
 * @author Gregory Morse
 */
public class PenroseLatticeTest extends TestCase {

  private void checkTerms(final Sequence seq, final int... expected) {
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testTerms() {
    checkTerms(new A302841(), 1, 5, 15, 10, 15, 35, 20, 40, 40, 40, 40, 50);
    checkTerms(new A302842(), 1, 5, 5, 10, 30, 20, 30, 35, 25, 55, 40, 65);
  }

  private void checkEdges(final Lattice lattice) {
    Set<Long> layer = Set.of(lattice.origin());
    final Set<Long> visited = new HashSet<>(layer);
    for (int depth = 0; depth < 30; ++depth) {
      final Set<Long> next = new HashSet<>();
      for (final long u : layer) {
        final Set<Long> children = new HashSet<>();
        for (int k = 0; k < lattice.neighbourCount(u); ++k) {
          final long v = lattice.neighbour(u, k);
          assertTrue(children.add(v));
          assertTrue(lattice.isAdjacent(v, u));
          if (visited.add(v)) {
            next.add(v);
          }
        }
      }
      layer = next;
    }
  }

  public void testAdjacency() {
    checkEdges(new PenroseLattice(false));
    checkEdges(new PenroseLattice(true));
  }
}
