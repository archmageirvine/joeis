package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155281 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 4,1 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155281 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155281() {
    super(4, "0,0 1,0 2,0 3,0 4,1 4,2");
  }
}
