package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342781 Positions of words in A342753 in which 1st digit != last digit.
 * @author Gregory Morse
 */
public class A342781 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342781() {
    super(A342753.words(), Condition.DIFFERENT_ENDS);
  }
}
