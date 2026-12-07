package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342778 Positions of words in A342753 in which the last digit is 0.
 * @author Gregory Morse
 */
public class A342778 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342778() {
    super(A342753.words(), Condition.END_ZERO);
  }
}
