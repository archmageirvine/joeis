package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344156 Numbers k such that the k-th word in A342910 has first digit = last digit.
 * @author Gregory Morse
 */
public class A344156 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344156() {
    super(A342910.words(), Condition.SAME_ENDS);
  }
}
