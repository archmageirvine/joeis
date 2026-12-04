package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145774 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * two adjacent vertically or two adjacent horizontally.
 * @author Gregory Morse
 */
public class A145774 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145774() {
    super(1, "11", Symmetry.HORIZONTAL);
  }
}
