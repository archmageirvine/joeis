package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342743 Positions of words in A341334 such that first digit = 0 and last digit = 1.
 * @author Gregory Morse
 */
public class A342743 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342743() {
    super(A341334.words(), Condition.ZERO_TO_ONE);
  }
}
