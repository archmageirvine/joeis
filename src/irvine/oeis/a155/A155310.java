package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155310 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,2 4,3 4,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155310 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155310() {
    super(4, "1,1 2,0 2,1 3,2 4,3 4,4");
  }
}
