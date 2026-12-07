package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155383 Number of ways to place zero or more nonadjacent 1,1 2,1 3,0 3,1 4,1 4,2 5,1 6,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155383 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155383() {
    super(6, "1,1 2,1 3,0 3,1 4,1 4,2 5,1 6,1");
  }
}
