package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155399 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 4,1 5,1 6,0 6,1 polyhexes in any orientation on a planar n X n X n triangular grid.
 * orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155399 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155399() {
    super(6, "1,0 1,1 2,0 3,0 4,1 5,1 6,0 6,1");
  }
}
