package irvine.oeis.a304;

import irvine.math.lattice.SubstitutionTilingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A304050 Coordination sequence for one of the inner vertices introduced in the first inflation-deflation step in a Half-Hex tiling.
 * @author Gregory Morse
 */
public class A304050 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A304050() {
    this(new SubstitutionTilingLattice(SubstitutionTilingLattice.Tiling.HALF_HEX));
  }

  private A304050(final SubstitutionTilingLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
