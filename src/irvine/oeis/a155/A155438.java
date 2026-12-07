package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155438 Number of ways to place zero or more nonadjacent 2,1 2,2 3,1 4,0 4,1 5,2 6,3 6,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155438 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155438() {
    super(6, "2,1 2,2 3,1 4,0 4,1 5,2 6,3 6,4");
  }
}
