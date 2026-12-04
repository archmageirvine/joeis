package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155391 Number of ways to place zero or more nonadjacent 1,1 2,1 3,1 4,0 4,1 5,2 6,3 7,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155391 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155391() {
    super(7, "1,1 2,1 3,1 4,0 4,1 5,2 6,3 7,4");
  }
}
