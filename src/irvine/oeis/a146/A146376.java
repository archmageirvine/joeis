package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146376 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0100-1111-0100 pattern in any orientation.
 * 0100-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146376 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146376() {
    super(1, "0100-1111-0100", Symmetry.DIAGONAL, true);
  }
}
