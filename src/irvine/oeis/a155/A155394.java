package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155394 Number of ways to place zero or more nonadjacent 1,1 2,1 3,0 3,1 4,2 4,3 5,2 6,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155394 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155394() {
    super(6, "1,1 2,1 3,0 3,1 4,2 4,3 5,2 6,2");
  }
}
