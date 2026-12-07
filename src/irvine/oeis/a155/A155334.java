package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155334 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 3,1 4,2 5,2 5,3 polyhexes in any orientation on a planar n X n X n triangular grid.
 * on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155334 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155334() {
    super(5, "1,0 1,1 2,1 3,1 4,2 5,2 5,3");
  }
}
