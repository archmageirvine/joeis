package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155245 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 2,2 3,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155245 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155245() {
    super(3, "0,0 1,0 2,1 2,2 3,3");
  }
}
