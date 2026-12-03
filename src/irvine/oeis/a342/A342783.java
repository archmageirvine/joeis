package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342783 Positions of words in A342753 having 1st digit 0 and last digit 1.
 * @author Gregory Morse
 */
public class A342783 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342783() {
    super(A342753.words(), Condition.ZERO_TO_ONE);
  }
}
