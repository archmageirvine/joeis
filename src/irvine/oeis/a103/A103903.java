package irvine.oeis.a103;

import irvine.oeis.RootLatticeCoordination;

/**
 * A103903 Square array T(n,k) read by antidiagonals: coordination sequence for lattice D_n.
 * @author Gregory Morse
 */
public class A103903 extends RootLatticeCoordination {

  /** Construct the sequence. */
  public A103903() {
    super(4, 4, Type.D);
  }
}
