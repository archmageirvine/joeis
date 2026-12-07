package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155373 Number of ways to place zero or more nonadjacent 1,1 2,1 3,0 3,1 3,2 3,3 4,2 5,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155373 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155373() {
    super(5, "1,1 2,1 3,0 3,1 3,2 3,3 4,2 5,3");
  }
}
