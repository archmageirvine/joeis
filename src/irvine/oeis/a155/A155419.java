package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155419 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,1 4,1 5,1 6,2 7,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155419 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155419() {
    super(7, "0,0 1,0 2,1 3,1 4,1 5,1 6,2 7,2");
  }
}
