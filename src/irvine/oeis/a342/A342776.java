package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342776 Positions of words in A342753 in which #0's &lt; #1's.
 * @author Gregory Morse
 */
public class A342776 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342776() {
    super(A342753.words(), Condition.MORE_ONES);
  }
}
