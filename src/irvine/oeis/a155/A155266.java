package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155266 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,1 3,1 3,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155266 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155266() {
    super(3, "0,0 1,0 1,1 2,1 3,1 3,2");
  }
}
