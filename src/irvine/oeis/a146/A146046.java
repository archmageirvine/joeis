package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146046 Number of n X n binary arrays with all ones connected only in a 2X2 block with tail 1,1 1,2 1,3 2,2 2,3 in any orientation.
 * in any orientation.
 * @author Gregory Morse
 */
public class A146046 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146046() {
    super(1, "111-011", Symmetry.NONE);
  }
}
