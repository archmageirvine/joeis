package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155219 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155219 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155219() {
    super(2, "0,0 1,0 2,0");
  }
}
