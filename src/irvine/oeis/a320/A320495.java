package irvine.oeis.a320;

import irvine.math.lattice.HexagonPackingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A320495
 * @author Gregory Morse
 */
public class A320495 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A320495() {
    this(new HexagonPackingLattice());
  }

  private A320495(final HexagonPackingLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
