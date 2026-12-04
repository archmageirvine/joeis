package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155432 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 2,1 3,2 3,3 4,2 4,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155432 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155432() {
    super(4, "1,0 1,1 2,0 2,1 3,2 3,3 4,2 4,3");
  }
}
