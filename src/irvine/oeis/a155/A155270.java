package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155270 Number of ways to place zero or more nonadjacent 1,1 2,1 3,1 3,2 4,0 4,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155270 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155270() {
    super(4, "1,1 2,1 3,1 3,2 4,0 4,1");
  }
}
