package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155346 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,1 4,1 5,2 5,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155346 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155346() {
    super(5, "1,0 1,1 2,0 3,1 4,1 5,2 5,3");
  }
}
