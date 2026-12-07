package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155425 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,2 3,3 4,2 5,2 6,3 polyhexes in any orientation on a planar n X n X n triangular grid.
 * orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155425 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155425() {
    super(6, "0,0 1,0 2,1 3,2 3,3 4,2 5,2 6,3");
  }
}
