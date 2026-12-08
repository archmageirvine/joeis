package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146155 Number of n X n binary arrays symmetric about main diagonal with all ones connected only either as two by three or three by two blocks.
 * three or three by two blocks.
 * @author Gregory Morse
 */
public class A146155 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146155() {
    super(1, "111-111", Symmetry.DIAGONAL, true);
  }
}
