package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155356 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,0 2,1 2,2 3,1 3,2 polyhexes in any orientation on a planar n X n X n triangular grid.
 * orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155356 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155356() {
    super(3, "0,0 1,0 1,1 2,0 2,1 2,2 3,1 3,2");
  }
}
