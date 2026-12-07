package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155260 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 2,2 3,1 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155260 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155260() {
    super(3, "1,0 1,1 2,1 2,2 3,1 4,2");
  }
}
