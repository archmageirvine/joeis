package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342744 Positions of words in A341334 such that first digit = 1 and last digit = 0.
 * @author Gregory Morse
 */
public class A342744 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342744() {
    super(A341334.words(), Condition.ONE_TO_ZERO);
  }
}
