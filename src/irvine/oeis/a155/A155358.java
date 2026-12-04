package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155358 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 2,2 3,1 3,2 4,2 4,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155358 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155358() {
    super(4, "1,0 1,1 2,1 2,2 3,1 3,2 4,2 4,3");
  }
}
