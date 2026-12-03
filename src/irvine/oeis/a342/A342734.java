package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342734 Positions of words in A341334 in which #0's &gt; #1's.
 * @author Gregory Morse
 */
public class A342734 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342734() {
    super(A341334.words(), Condition.MORE_ZEROES);
  }
}
