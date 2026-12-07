package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155361 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 2,2 3,1 3,3 4,2 4,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155361 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155361() {
    super(4, "1,1 2,0 2,1 2,2 3,1 3,3 4,2 4,3");
  }
}
