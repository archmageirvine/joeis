package irvine.oeis.a103;

import irvine.oeis.RootLatticeCoordination;

/**
 * A103883 Square array A(n,k) read by antidiagonals: coordination sequence for lattice B_n.
 * @author Gregory Morse
 */
public class A103883 extends RootLatticeCoordination {

  /** Construct the sequence. */
  public A103883() {
    super(2, 2, Type.B);
  }
}
