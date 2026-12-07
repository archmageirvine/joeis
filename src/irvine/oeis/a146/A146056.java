package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146056 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 2X3 U in any orientation.
 * only in a 2X3 U in any orientation.
 * @author Gregory Morse
 */
public class A146056 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146056() {
    super(1, "101-111", Symmetry.AXES);
  }
}
