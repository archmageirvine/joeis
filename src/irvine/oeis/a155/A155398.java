package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155398 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,1 4,2 5,2 5,3 6,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155398 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155398() {
    super(6, "1,1 2,0 2,1 3,1 4,2 5,2 5,3 6,2");
  }
}
