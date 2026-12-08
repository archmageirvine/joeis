package irvine.oeis;

import irvine.math.lattice.FccOrbitGrowth;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.math.z.Z;
import irvine.oeis.a147.A147552;
import junit.framework.TestCase;

/**
 * Cross-checks the f.c.c. orbit counts against unquotiented cell evolution.
 * @author Gregory Morse
 */
public class FccOrbitGrowthTest extends TestCase {

  public void testPlaneProjection() {
    final Lattice lattice = Lattices.FCC;
    final MonotoneLatticeGrowth full = new MonotoneLatticeGrowth(lattice, 1, 1, lattice.origin());
    final FccOrbitGrowth orbit = new FccOrbitGrowth();
    final Sequence sequence = new A147552();
    assertEquals(Z.ZERO, sequence.next());
    long total = 0;
    for (int n = 1; n <= 43; ++n) {
      final int births = full.size(p -> lattice.ordinate(p, 2) == 0);
      assertEquals("births at stage " + n, births, orbit.planeBirths());
      total += births;
      assertEquals(Z.valueOf(total), sequence.next());
      full.advance();
      orbit.advance();
    }
  }
}
