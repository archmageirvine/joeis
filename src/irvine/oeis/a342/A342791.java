package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342791 Positions in A342753 of words in which #0's - #1's is odd.
 * @author Gregory Morse
 */
public class A342791 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342791() {
    super(A342753.words(), Condition.ODD_BALANCE);
  }
}
