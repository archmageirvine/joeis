package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155363 Number of ways to place zero or more nonadjacent 1,0 2,0 2,1 2,2 3,0 4,0 4,1 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155363 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155363() {
    super(5, "1,0 2,0 2,1 2,2 3,0 4,0 4,1 5,2");
  }
}
