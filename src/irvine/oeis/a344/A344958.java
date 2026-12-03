package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344958 Positions of words in A341258 starting with 1 and ending with 0.
 * @author Gregory Morse
 */
public class A344958 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344958() {
    super(A341258.words(), Condition.ONE_TO_ZERO);
  }
}
