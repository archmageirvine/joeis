package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155389 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 4,1 4,2 4,3 4,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155389 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155389() {
    super(4, "0,0 1,0 2,0 3,0 4,1 4,2 4,3 4,4");
  }
}
