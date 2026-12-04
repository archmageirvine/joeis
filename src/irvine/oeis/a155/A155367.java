package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155367 Number of ways to place zero or more nonadjacent (0,0) (1,0) (1,1) (2,0) (3,1) (4,0) (4,1) (5,1) polyhexes in any orientation on a planar n X n X n triangular grid.
 * polyhexes in any orientation on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155367 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155367() {
    super(5, "0,0 1,0 1,1 2,0 3,1 4,0 4,1 5,1");
  }
}
