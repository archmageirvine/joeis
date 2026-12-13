package irvine.oeis.a302;

import irvine.math.lattice.PenroseLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A302842 Coordination sequence for a node with 5-fold symmetry in a Penrose rhomb tiling beginning with a central 'Sun' configuration.
 * @author Gregory Morse
 */
public class A302842 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A302842() {
    this(new PenroseLattice(true));
  }

  private A302842(final PenroseLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
