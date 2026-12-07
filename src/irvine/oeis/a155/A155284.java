package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155284 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 3,1 4,2 4,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155284 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155284() {
    super(4, "1,0 1,1 2,1 3,1 4,2 4,3");
  }
}
