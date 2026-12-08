package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145967 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a one by five or five by one block.
 * or five by one block.
 * @author Gregory Morse
 */
public class A145967 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145967() {
    super(1, "11111", Symmetry.DIAGONAL, true);
  }
}
