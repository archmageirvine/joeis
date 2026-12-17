package irvine.oeis.a403;

import irvine.math.lattice.DiamondPolytypeLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A403318 Coordination sequence for the cubic-layer atoms of the 8H (ABACBABC) stacking of diamond that lie next to a hexagonal layer and are bonded to it.
 * @author Sean A. Irvine
 */
public class A403318 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A403318() {
    this(new DiamondPolytypeLattice("ABACBABC"));
  }

  private A403318(final DiamondPolytypeLattice lattice) {
    super(lattice, lattice.toPoint(0, 0, 1), false);
  }
}
