package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155303 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 2,2 3,0 3,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155303 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155303() {
    super(3, "0,0 1,0 2,1 2,2 3,0 3,1");
  }
}
