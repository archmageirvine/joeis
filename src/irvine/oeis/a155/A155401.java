package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155401 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,1 4,1 5,2 6,2 7,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155401 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155401() {
    super(7, "0,0 1,0 2,0 3,1 4,1 5,2 6,2 7,2");
  }
}
