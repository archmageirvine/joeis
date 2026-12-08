package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146912 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0100-1110-0111-0010 pattern in any orientation.
 * 0100-1110-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146912 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146912() {
    super(1, "0100-1110-0111-0010", Symmetry.DIAGONAL, true);
  }
}
