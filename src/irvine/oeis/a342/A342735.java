package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342735 Positions of words in A341334 in which first digit = last digit.
 * @author Gregory Morse
 */
public class A342735 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342735() {
    super(A341334.words(), Condition.SAME_ENDS);
  }
}
