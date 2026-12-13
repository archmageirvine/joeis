package irvine.oeis.a103;

import irvine.oeis.RootLatticeCoordination;

/**
 * A103884 Square array A(n,k) read by antidiagonals: row n gives coordination sequence for lattice C_n.
 * @author Gregory Morse
 */
public class A103884 extends RootLatticeCoordination {

  /** Construct the sequence. */
  public A103884() {
    super(2, 2, Type.C);
  }
}
