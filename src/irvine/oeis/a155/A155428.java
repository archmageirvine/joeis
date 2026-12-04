package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155428 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,2 4,3 5,4 5,5 6,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155428 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155428() {
    super(6, "1,1 2,0 2,1 3,2 4,3 5,4 5,5 6,4");
  }
}
