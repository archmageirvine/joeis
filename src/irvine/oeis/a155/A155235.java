package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155235 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 2,1 3,0 polyhexes in any orientation on a planar n X n X n triangular grid.
 * planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155235 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155235() {
    super(3, "0,0 1,0 2,0 2,1 3,0");
  }
}
