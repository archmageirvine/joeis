package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145997 Number of n X n binary arrays with all ones connected only in a 3X3 plus 2,1 2,2 2,3 1,2 3,2.
 * @author Gregory Morse
 */
public class A145997 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145997() {
    super(1, "010-111-010", Symmetry.NONE);
  }
}
