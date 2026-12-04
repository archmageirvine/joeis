package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155330 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 4,0 5,0 6,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155330 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155330() {
    super(6, "0,0 1,0 2,0 3,0 4,0 5,0 6,0");
  }
}
