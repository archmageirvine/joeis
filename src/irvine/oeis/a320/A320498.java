package irvine.oeis.a320;

import irvine.math.lattice.HexagonPackingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A320498
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A320498 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A320498() {
    this(new HexagonPackingLattice());
  }

  private A320498(final HexagonPackingLattice lattice) {
    super(lattice, lattice.toPoint(-1, 0), false);
  }
}
