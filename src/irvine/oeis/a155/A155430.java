package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155430 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,2 4,3 5,4 6,5 7,5 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155430 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155430() {
    super(7, "0,0 1,0 2,1 3,2 4,3 5,4 6,5 7,5");
  }
}
