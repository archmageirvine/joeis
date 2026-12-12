package irvine.oeis.a304;

import irvine.math.lattice.SubstitutionTilingLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A304076
 * @author Gregory Morse
 */
public class A304076 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A304076() {
    this(new SubstitutionTilingLattice(SubstitutionTilingLattice.Tiling.CHAIR_MIDPOINT));
  }

  private A304076(final SubstitutionTilingLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
