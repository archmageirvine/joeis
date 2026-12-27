package irvine.oeis.a403;

import irvine.math.lattice.DiamondPolytypeLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A403319 Coordination sequence for the cubic-layer atoms of the 8H (ABACBABC) stacking of diamond that lie next to a hexagonal layer and are bonded to the middle cubic layer.
 * @author Sean A. Irvine
 */
public class A403319 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A403319() {
    this(new DiamondPolytypeLattice("ABACBABC"));
  }

  private A403319(final DiamondPolytypeLattice lattice) {
    super(lattice, lattice.toPoint(0, 0, 0), false);
  }
}
