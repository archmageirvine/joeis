package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155256 Number of ways to place zero or more nonadjacent 1,1 2,1 2,2 3,1 4,0 4,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155256 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155256() {
    super(4, "1,1 2,1 2,2 3,1 4,0 4,1");
  }
}
