package irvine.oeis.a320;

import irvine.math.lattice.HexagonPackingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A320497 Coordination sequence of thinnest 5-neighbor packing of the plane with congruent hexagons with respect to a point of type C.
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
