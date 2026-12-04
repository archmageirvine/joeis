package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145791 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only either four adjacent vertically or four adjacent horizontally.
 * only either four adjacent vertically or four adjacent horizontally.
 * @author Gregory Morse
 */
public class A145791 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145791() {
    super(1, "1111", Symmetry.AXES);
  }
}
