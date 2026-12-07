package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344957 Positions of words in A341258 starting with 0 and ending with 1.
 * @author Gregory Morse
 */
public class A344957 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344957() {
    super(A341258.words(), Condition.ZERO_TO_ONE);
  }
}
