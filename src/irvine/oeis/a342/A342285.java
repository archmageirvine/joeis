package irvine.oeis.a342;

import irvine.math.lattice.GoldbergSectorLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A342285 Coordination sequence with respect to the central vertex of a dodecagon-based tiling of the plane by copies of a certain Goldberg quadrilateral tile.
 * @author Gregory Morse
 */
public class A342285 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A342285() {
    this(new GoldbergSectorLattice());
  }

  private A342285(final GoldbergSectorLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
