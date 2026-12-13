package irvine.oeis.a302;

import irvine.math.lattice.PenroseLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A302841 Coordination sequence for a node with 5-fold symmetry in a Penrose rhomb tiling beginning with a central 'Star' configuration.
 * @author Gregory Morse
 */
public class A302841 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A302841() {
    this(new PenroseLattice(false));
  }

  private A302841(final PenroseLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
