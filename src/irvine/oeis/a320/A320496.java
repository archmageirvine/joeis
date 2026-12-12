package irvine.oeis.a320;

import irvine.math.lattice.HexagonPackingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A320496
 * @author Gregory Morse
 */
public class A320496 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A320496() {
    this(new HexagonPackingLattice());
  }

  private A320496(final HexagonPackingLattice lattice) {
    super(lattice, lattice.toPoint(0, 1), false);
  }
}
