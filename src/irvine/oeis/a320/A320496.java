package irvine.oeis.a320;

import irvine.math.lattice.HexagonPackingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A320496 Coordination sequence of thinnest 5-neighbor packing of the plane with congruent hexagons with respect to a point of type B.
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
