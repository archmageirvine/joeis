package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155406 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 2,2 3,0 3,1 4,2 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155406 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155406() {
    super(5, "0,0 1,0 2,1 2,2 3,0 3,1 4,2 5,2");
  }
}
