package irvine.oeis.a342;

import irvine.math.lattice.GoldbergSectorLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A342285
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
