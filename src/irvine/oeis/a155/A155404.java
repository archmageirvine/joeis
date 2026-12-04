package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155404 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 2,2 3,0 3,1 4,0 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155404 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155404() {
    super(4, "0,0 1,0 2,1 2,2 3,0 3,1 4,0 4,2");
  }
}
