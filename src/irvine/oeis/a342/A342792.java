package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342792 Positions in A342753 of words in which #0's - #1's is even.
 * @author Gregory Morse
 */
public class A342792 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342792() {
    super(A342753.words(), Condition.EVEN_BALANCE);
  }
}
