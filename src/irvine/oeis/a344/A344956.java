package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344956 Positions of words in A341258 starting with 0 and ending with 0.
 * @author Gregory Morse
 */
public class A344956 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344956() {
    super(A341258.words(), Condition.ZERO_TO_ZERO);
  }
}
