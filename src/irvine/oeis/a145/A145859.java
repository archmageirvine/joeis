package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145859 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in two by two blocks.
 * only in two by two blocks.
 * @author Gregory Morse
 */
public class A145859 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145859() {
    super(1, "11-11", Symmetry.AXES);
  }
}
