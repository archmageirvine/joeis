package irvine.oeis.a304;

import irvine.math.lattice.SubstitutionTilingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A304077 Coordination sequence for one of the inner vertices introduced in the first inflation-deflation step in a chair tiling (see Comments for precise definition).
 * @author Gregory Morse
 */
public class A304077 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A304077() {
    this(new SubstitutionTilingLattice(SubstitutionTilingLattice.Tiling.CHAIR_VERTEX));
  }

  private A304077(final SubstitutionTilingLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
