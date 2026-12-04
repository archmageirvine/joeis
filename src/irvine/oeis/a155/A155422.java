package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155422 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,1 4,1 5,2 6,1 6,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155422 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155422() {
    super(6, "1,0 1,1 2,0 3,1 4,1 5,2 6,1 6,2");
  }
}
