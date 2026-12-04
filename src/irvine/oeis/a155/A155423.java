package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155423 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,1 4,2 5,2 6,3 7,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155423 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155423() {
    super(7, "0,0 1,0 2,1 3,1 4,2 5,2 6,3 7,3");
  }
}
