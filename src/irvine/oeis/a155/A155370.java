package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155370 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,1 3,1 4,1 4,2 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155370 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155370() {
    super(5, "0,0 1,0 1,1 2,1 3,1 4,1 4,2 5,2");
  }
}
