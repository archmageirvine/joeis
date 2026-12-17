package irvine.oeis.a403;

import irvine.math.lattice.DiamondPolytypeLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A403317 Coordination sequence for the hexagonal-layer atoms of the 8H (ABACBABC) stacking of diamond.
 * @author Sean A. Irvine
 */
public class A403317 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A403317() {
    this(new DiamondPolytypeLattice("ABACBABC"));
  }

  private A403317(final DiamondPolytypeLattice lattice) {
    super(lattice, lattice.toPoint(0, 0, 2), false);
  }
}
