package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155427 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,2 4,2 5,3 6,4 7,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155427 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155427() {
    super(7, "0,0 1,0 2,1 3,2 4,2 5,3 6,4 7,4");
  }
}
