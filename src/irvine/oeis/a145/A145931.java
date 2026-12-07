package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145931 Number of n X n binary arrays symmetric under 90-degree rotation with all ones connected only in a T-shape (1,1), (1,2), (1,3), (2,2) in any orientation.
 * T-shape (1,1), (1,2), (1,3), (2,2) in any orientation.
 * @author Gregory Morse
 */
public class A145931 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145931() {
    super(1, "111-010", Symmetry.QUARTER_TURN);
  }
}
