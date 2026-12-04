package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155434 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 2,2 3,0 4,0 5,1 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155434 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155434() {
    super(5, "1,0 1,1 2,0 2,2 3,0 4,0 5,1 5,2");
  }
}
