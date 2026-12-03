package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342740 Positions in A341334 of words that end with 0.
 * @author Gregory Morse
 */
public class A342740 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342740() {
    super(A341334.words(), Condition.END_ZERO);
  }
}
