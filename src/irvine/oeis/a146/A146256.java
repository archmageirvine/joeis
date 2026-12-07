package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146256 Number of n X n binary arrays with all ones connected only in a 110-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146256 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146256() {
    super(1, "110-111-101", Symmetry.NONE);
  }
}
