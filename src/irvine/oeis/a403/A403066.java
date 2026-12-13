package irvine.oeis.a403;

import irvine.math.lattice.DiamondPolytypeLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A403066 Coordination sequence for the atoms of the hexagonal layers of the 6H (ABCACB) stacking of the tetrahedral (diamond-type) network.
 * @author Gregory Morse
 */
public class A403066 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A403066() {
    this(new DiamondPolytypeLattice("ABCACB"));
  }

  private A403066(final DiamondPolytypeLattice lattice) {
    super(lattice, lattice.toPoint(0, 0, 0), false);
  }
}
