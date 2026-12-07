package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146216 Number of n X n binary arrays with all ones connected only in a 101-111-010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146216 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146216() {
    super(1, "101-111-010", Symmetry.NONE);
  }
}
