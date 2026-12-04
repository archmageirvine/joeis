package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145860 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in two by two blocks.
 * blocks.
 * @author Gregory Morse
 */
public class A145860 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145860() {
    super(1, "11-11", Symmetry.DIAGONAL);
  }
}
