package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342785 Positions of words in A342753 having 1st digit 1 and last digit 1.
 * @author Gregory Morse
 */
public class A342785 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342785() {
    super(A342753.words(), Condition.ONE_TO_ONE);
  }
}
