package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155321 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,0 3,1 3,2 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155321 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155321() {
    super(4, "0,0 1,0 1,1 2,0 3,1 3,2 4,2");
  }
}
