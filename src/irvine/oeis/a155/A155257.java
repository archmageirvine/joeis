package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155257 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,0 3,0 3,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155257 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155257() {
    super(3, "0,0 1,0 1,1 2,0 3,0 3,1");
  }
}
