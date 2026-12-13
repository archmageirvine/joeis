package irvine.oeis.a403;

import irvine.math.lattice.DiamondPolytypeLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A403291
 * @author Gregory Morse
 */
public class A403291 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A403291() {
    this(new DiamondPolytypeLattice("ABCACB"));
  }

  private A403291(final DiamondPolytypeLattice lattice) {
    super(lattice, lattice.toPoint(0, 0, 2), false);
  }
}
