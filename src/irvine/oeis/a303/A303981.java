package irvine.oeis.a303;

import irvine.math.lattice.AmmannBeenkerLattice;
import irvine.oeis.CoordinationShellSequence;

/**
 * A303981
 * @author Gregory Morse
 */
public class A303981 extends CoordinationShellSequence {

  /** Construct the sequence. */
  public A303981() {
    this(new AmmannBeenkerLattice());
  }

  private A303981(final AmmannBeenkerLattice lattice) {
    super(lattice, lattice.origin(), false);
  }
}
