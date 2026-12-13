package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.SubstitutionTilingLattice;
import irvine.math.z.Z;
import irvine.oeis.a304.A304050;
import irvine.oeis.a304.A304076;
import irvine.oeis.a304.A304077;
import junit.framework.TestCase;

/**
 * Check initial coordination numbers and reciprocity across expanding tiling patches.
 * @author Gregory Morse
 */
public class SubstitutionTilingTest extends TestCase {

  private void checkTerms(final Sequence seq, final int... expected) {
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testTerms() {
    checkTerms(new A304050(), 1, 6, 18, 30, 36, 48, 72, 78, 78, 96, 120, 138);
    checkTerms(new A304076(), 1, 2, 4, 8, 16, 24, 39, 44, 61, 72, 98, 88);
    checkTerms(new A304077(), 1, 4, 12, 24, 36, 52, 52, 72, 92, 120, 84, 104);
  }

  public void testAdjacency() {
    for (final SubstitutionTilingLattice.Tiling tiling : SubstitutionTilingLattice.Tiling.values()) {
      final Lattice lattice = new SubstitutionTilingLattice(tiling);
      Set<Long> layer = Set.of(lattice.origin());
      final Set<Long> visited = new HashSet<>(layer);
      for (int depth = 0; depth < 24; ++depth) {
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
  }
}
