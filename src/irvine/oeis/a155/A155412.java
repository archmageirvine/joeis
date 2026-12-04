package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155412 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,1 3,2 4,3 5,2 5,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155412 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155412() {
    super(5, "1,0 1,1 2,0 3,1 3,2 4,3 5,2 5,3");
  }
}
