package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342775 Positions of words in A342753 in which #0's = #1's.
 * @author Gregory Morse
 */
public class A342775 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342775() {
    super(A342753.words(), Condition.BALANCED);
  }
}
