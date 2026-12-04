package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155351 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,2 4,3 5,4 6,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155351 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155351() {
    super(6, "0,0 1,0 2,1 3,2 4,3 5,4 6,4");
  }
}
