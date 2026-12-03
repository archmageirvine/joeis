package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342745 Positions of words in A341334 such that first digit = 1 and last digit = 1.
 * @author Gregory Morse
 */
public class A342745 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342745() {
    super(A341334.words(), Condition.ONE_TO_ONE);
  }
}
