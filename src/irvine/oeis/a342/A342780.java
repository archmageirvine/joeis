package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342780 Positions of words in A342753 in which 1st digit = last digit.
 * @author Gregory Morse
 */
public class A342780 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342780() {
    super(A342753.words(), Condition.SAME_ENDS);
  }
}
