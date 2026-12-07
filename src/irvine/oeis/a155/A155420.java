package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155420 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,2 4,2 5,3 5,4 6,3 polyhexes in any orientation on a planar n X n X n triangular grid.
 * orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155420 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155420() {
    super(6, "1,1 2,0 2,1 3,2 4,2 5,3 5,4 6,3");
  }
}
