package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155375 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 2,1 3,0 4,0 4,1 5,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155375 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155375() {
    super(5, "0,0 1,0 2,0 2,1 3,0 4,0 4,1 5,0");
  }
}
