package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155380 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 3,1 3,2 4,2 5,2 5,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155380 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155380() {
    super(5, "1,0 1,1 2,1 3,1 3,2 4,2 5,2 5,3");
  }
}
