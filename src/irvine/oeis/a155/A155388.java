package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155388 Number of ways to place zero or more nonadjacent 1,1 2,1 3,1 4,1 5,1 6,0 6,1 7,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155388 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155388() {
    super(7, "1,1 2,1 3,1 4,1 5,1 6,0 6,1 7,2");
  }
}
