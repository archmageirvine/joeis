package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155304 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,1 3,2 4,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155304 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155304() {
    super(4, "1,0 1,1 2,0 3,1 3,2 4,3");
  }
}
