package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155324 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,1 3,2 4,1 5,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155324 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155324() {
    super(5, "1,1 2,0 2,1 3,1 3,2 4,1 5,1");
  }
}
