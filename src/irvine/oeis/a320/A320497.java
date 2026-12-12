package irvine.oeis.a320;

import irvine.math.lattice.HexagonPackingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A320497
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A320497 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A320497() {
    this(new HexagonPackingLattice());
  }

  private A320497(final HexagonPackingLattice lattice) {
    super(lattice, lattice.toPoint(0, -1), false);
  }
}
