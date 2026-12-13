package irvine.oeis.a108;

import irvine.oeis.RootLatticeCoordination;

/**
 * A108998 Square array, read by antidiagonals, where row n equals the coordination sequence of B_n lattice, for n &gt;= 0.
 * @author Gregory Morse
 */
public class A108998 extends RootLatticeCoordination {

  /** Construct the sequence. */
  public A108998() {
    super(0, 0, Type.B);
  }
}
