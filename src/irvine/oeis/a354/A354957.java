package irvine.oeis.a354;

import irvine.math.lattice.ManhattanHexagonalLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A354957 Coordination sequence for the Manhattan hexagonal lattice with respect to the origin.
 * @author Gregory Morse
 */
public class A354957 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A354957() {
    this(new ManhattanHexagonalLattice());
  }

  private A354957(final ManhattanHexagonalLattice lattice) {
    super(lattice, lattice.origin(), true);
  }
}
