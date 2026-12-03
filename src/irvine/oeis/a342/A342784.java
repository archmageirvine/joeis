package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342784 Positions of words in A342753 having 1st digit 1 and last digit 0.
 * @author Gregory Morse
 */
public class A342784 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342784() {
    super(A342753.words(), Condition.ONE_TO_ZERO);
  }
}
