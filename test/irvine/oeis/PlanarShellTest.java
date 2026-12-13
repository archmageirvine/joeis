package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.GoldbergSectorLattice;
import irvine.math.lattice.HexagonPackingLattice;
import irvine.math.lattice.Lattice;
import irvine.math.z.Z;
import irvine.oeis.a383.A383338;
import junit.framework.TestCase;

/**
 * Check reciprocity of the tiling edges and small Greek-cross dimensions.
 * @author Gregory Morse
 */
public class PlanarShellTest extends TestCase {

  private void checkReciprocal(final Lattice lattice, final long root) {
    Set<Long> layer = Set.of(root);
    final Set<Long> visited = new HashSet<>(layer);
    for (int depth = 0; depth < 16; ++depth) {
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
    final Lattice packing = new HexagonPackingLattice();
    checkReciprocal(packing, packing.origin());
    final Lattice goldberg = new GoldbergSectorLattice();
    checkReciprocal(goldberg, goldberg.origin());
  }

  public void testGreekCross() {
    final A383338 seq = new A383338();
    for (int k = 1; k <= 14; ++k) {
      assertEquals(Z.TWO, seq.matrixElement(1, k));
      assertEquals(Z.valueOf(4L * k), seq.matrixElement(2, k));
      assertEquals(Z.valueOf(6L * k * k + 2), seq.matrixElement(3, k));
    }
  }
}
