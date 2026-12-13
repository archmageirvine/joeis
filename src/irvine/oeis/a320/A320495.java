package irvine.oeis.a320;

import irvine.math.lattice.HexagonPackingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A320495 Coordination sequence of thinnest 5-neighbor packing of the plane with congruent hexagons with respect to a point of type A.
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
