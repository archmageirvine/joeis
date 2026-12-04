package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155349 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,1 4,2 5,1 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155349 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155349() {
    super(5, "1,0 1,1 2,0 3,1 4,2 5,1 5,2");
  }
}
