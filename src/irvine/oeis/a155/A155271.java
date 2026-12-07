package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155271 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 2,1 3,0 4,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155271 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155271() {
    super(4, "0,0 1,0 2,0 2,1 3,0 4,0");
  }
}
