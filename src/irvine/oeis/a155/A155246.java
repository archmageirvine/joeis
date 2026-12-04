package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155246 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,1 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155246 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155246() {
    super(4, "0,0 1,0 2,1 3,1 4,2");
  }
}
