package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155326 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 3,1 4,0 5,1 polyhexes in any orientation on a planar n X n X n triangular grid.
 * on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155326 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155326() {
    super(4, "1,0 1,1 2,0 3,0 3,1 4,0 5,1");
  }
}
