package irvine.oeis.a342;

import irvine.math.lattice.TetrastixLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A342235 Coordination sequence of David Eppstein's "Tetrastix" graph.
 * @author Gregory Morse
 */
public class A342235 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A342235() {
    this(new TetrastixLattice());
  }

  private A342235(final TetrastixLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
