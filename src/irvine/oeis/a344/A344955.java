package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344955 Positions of words in A341258 in which the first digit != last digit.
 * @author Gregory Morse
 */
public class A344955 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344955() {
    super(A341258.words(), Condition.DIFFERENT_ENDS);
  }
}
