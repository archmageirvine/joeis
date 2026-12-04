package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155435 Number of ways to place zero or more nonadjacent 2,1 2,2 3,0 3,1 3,3 4,2 4,3 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155435 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155435() {
    super(4, "2,1 2,2 3,0 3,1 3,3 4,2 4,3 5,2");
  }
}
