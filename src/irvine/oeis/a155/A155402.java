package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155402 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,1 4,2 5,3 5,4 5,5 polyhexes in any orientation on a planar n X n X n triangular grid.
 * orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155402 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155402() {
    super(5, "0,0 1,0 2,0 3,1 4,2 5,3 5,4 5,5");
  }
}
