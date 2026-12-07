package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155352 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 2,2 3,0 4,1 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155352 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155352() {
    super(4, "1,0 1,1 2,0 2,2 3,0 4,1 4,2");
  }
}
