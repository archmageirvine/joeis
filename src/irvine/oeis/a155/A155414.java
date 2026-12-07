package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155414 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,0 3,1 4,0 5,1 6,1 polyhexes in any orientation on a planar n X n X n triangular grid.
 * orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155414 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155414() {
    super(6, "0,0 1,0 2,1 3,0 3,1 4,0 5,1 6,1");
  }
}
