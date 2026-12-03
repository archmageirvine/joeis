package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342732 Positions of words in A341334 in which #0's = #1's.
 * @author Gregory Morse
 */
public class A342732 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342732() {
    super(A341334.words(), Condition.BALANCED);
  }
}
