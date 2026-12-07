package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155360 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,0 2,2 3,0 3,1 3,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155360 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155360() {
    super(3, "0,0 1,0 1,1 2,0 2,2 3,0 3,1 3,2");
  }
}
