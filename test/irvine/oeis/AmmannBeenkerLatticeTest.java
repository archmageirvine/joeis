package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.AmmannBeenkerLattice;
import irvine.math.lattice.Lattice;
import irvine.math.z.Z;
import irvine.oeis.a303.A303981;
import irvine.oeis.a304.A304033;
import junit.framework.TestCase;

/**
 * Check the eightfold root and the shared spatial cache.
 * @author Gregory Morse
 */
public class AmmannBeenkerLatticeTest extends TestCase {

  private void checkTerms(final Sequence seq, final int... expected) {
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testTerms() {
    checkTerms(new A303981(), 1, 8, 16, 32, 32, 40, 48, 72, 64, 96, 80, 104);
    checkTerms(new A304033(), 1, 9, 25, 57, 89, 129, 177, 249, 313, 409, 489, 593);
  }

  public void testAdjacency() {
    final Lattice lattice = new AmmannBeenkerLattice();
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

  public void testPenroseRegression() {
    final PenroseLatticeTest penrose = new PenroseLatticeTest();
    penrose.testTerms();
    penrose.testAdjacency();
  }
}
