package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342777 Positions of words in A342753 in which #0's &gt; #1's.
 * @author Gregory Morse
 */
public class A342777 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342777() {
    super(A342753.words(), Condition.MORE_ZEROES);
  }
}
