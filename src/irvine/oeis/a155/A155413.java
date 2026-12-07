package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155413 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 2,2 3,3 4,3 5,4 5,5 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155413 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155413() {
    super(5, "0,0 1,0 2,1 2,2 3,3 4,3 5,4 5,5");
  }
}
