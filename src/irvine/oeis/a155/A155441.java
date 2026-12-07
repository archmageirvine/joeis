package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155441 Number of ways to place zero or more nonadjacent 2,1 3,0 3,1 3,3 4,2 4,3 5,1 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155441 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155441() {
    super(5, "2,1 3,0 3,1 3,3 4,2 4,3 5,1 5,2");
  }
}
