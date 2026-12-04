package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155359 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 2,2 3,1 3,2 4,3 5,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155359 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155359() {
    super(5, "1,1 2,0 2,1 2,2 3,1 3,2 4,3 5,4");
  }
}
