package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342779 Positions of words in A342753 in which the last digit is 1.
 * @author Gregory Morse
 */
public class A342779 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342779() {
    super(A342753.words(), Condition.END_ONE);
  }
}
