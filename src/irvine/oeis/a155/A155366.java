package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155366 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,0 3,0 4,0 5,0 5,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155366 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155366() {
    super(5, "0,0 1,0 1,1 2,0 3,0 4,0 5,0 5,1");
  }
}
