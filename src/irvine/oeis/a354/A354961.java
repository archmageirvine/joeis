package irvine.oeis.a354;

import irvine.math.lattice.ManhattanCubicLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A354961 Coordination sequence for the Manhattan cubic lattice.
 * @author Gregory Morse
 */
public class A354961 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A354961() {
    this(new ManhattanCubicLattice());
  }

  private A354961(final ManhattanCubicLattice lattice) {
    super(lattice, lattice.origin(), true);
  }
}
