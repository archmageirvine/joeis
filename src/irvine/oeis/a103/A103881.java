package irvine.oeis.a103;

import irvine.oeis.RootLatticeCoordination;

/**
 * A103881 Square array T(n,k) (n &gt;= 1, k &gt;= 0) read by antidiagonals: coordination sequence for root lattice A_n.
 * @author Gregory Morse
 */
public class A103881 extends RootLatticeCoordination {

  /** Construct the sequence. */
  public A103881() {
    super(1, 1, Type.A);
  }
}
