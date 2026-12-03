package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344959 Positions of words in A341258 starting with 1 and ending with 1.
 * @author Gregory Morse
 */
public class A344959 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344959() {
    super(A341258.words(), Condition.ONE_TO_ONE);
  }
}
