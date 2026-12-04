package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155431 Number of ways to place zero or more nonadjacent 2,0 2,1 3,0 3,1 3,2 3,3 4,1 5,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155431 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155431() {
    super(5, "2,0 2,1 3,0 3,1 3,2 3,3 4,1 5,1");
  }
}
