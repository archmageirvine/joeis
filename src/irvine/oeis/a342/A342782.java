package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342782 Positions of words in A342753 having 1st digit 0 and last digit 0.
 * @author Gregory Morse
 */
public class A342782 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342782() {
    super(A342753.words(), Condition.ZERO_TO_ZERO);
  }
}
