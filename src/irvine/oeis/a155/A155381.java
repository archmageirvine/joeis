package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155381 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 2,1 3,2 3,3 4,3 5,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155381 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155381() {
    super(5, "0,0 1,0 2,0 2,1 3,2 3,3 4,3 5,3");
  }
}
