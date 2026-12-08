package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146573 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0100-0100-1111 pattern in any orientation.
 * 0100-0100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146573 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146573() {
    super(1, "0100-0100-1111", Symmetry.DIAGONAL, true);
  }
}
