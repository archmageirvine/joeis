package irvine.oeis.a403;

import irvine.math.lattice.DiamondPolytypeLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A403005
 * @author Gregory Morse
 */
public class A403005 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A403005() {
    this(new DiamondPolytypeLattice("ABAC"));
  }

  private A403005(final DiamondPolytypeLattice lattice) {
    super(lattice, lattice.toPoint(0, 0, 2), false);
  }
}
