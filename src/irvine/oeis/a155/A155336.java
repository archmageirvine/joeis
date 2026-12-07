package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155336 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 4,1 5,2 5,3 polyhexes in any orientation on a planar n X n X n triangular grid.
 * on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155336 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155336() {
    super(5, "1,0 1,1 2,0 3,0 4,1 5,2 5,3");
  }
}
