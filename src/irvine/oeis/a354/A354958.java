package irvine.oeis.a354;

import irvine.math.lattice.ManhattanHexagonalLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A354958 Coordination sequence for the Manhattan hexagonal lattice with respect to the point (X=0, Y=1).
 * @author Gregory Morse
 */
public class A354958 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A354958() {
    this(new ManhattanHexagonalLattice());
  }

  private A354958(final ManhattanHexagonalLattice lattice) {
    // The Y direction of the diagram is the diagonal in these coordinates.
    super(lattice, lattice.toPoint(1, 1), true);
  }
}
