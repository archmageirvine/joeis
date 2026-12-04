package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145775 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * only either two adjacent vertically or two adjacent horizontally.
 * @author Gregory Morse
 */
public class A145775 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145775() {
    super(1, "11", Symmetry.AXES);
  }
}
