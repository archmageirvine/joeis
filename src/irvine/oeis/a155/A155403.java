package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155403 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,1 4,2 5,3 6,3 7,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155403 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155403() {
    super(7, "0,0 1,0 2,0 3,1 4,2 5,3 6,3 7,3");
  }
}
