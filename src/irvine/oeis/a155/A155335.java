package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155335 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,1 4,1 5,2 6,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155335 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155335() {
    super(6, "0,0 1,0 2,0 3,1 4,1 5,2 6,3");
  }
}
