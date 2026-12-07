package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155392 Number of ways to place zero or more nonadjacent 1,1 2,1 3,0 3,1 4,2 4,3 4,4 5,2 polyhexes in any orientation on a planar n X n X n triangular grid.
 * orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155392 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155392() {
    super(5, "1,1 2,1 3,0 3,1 4,2 4,3 4,4 5,2");
  }
}
