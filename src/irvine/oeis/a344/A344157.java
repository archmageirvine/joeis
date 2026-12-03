package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344157 Numbers k such that the k-th word in A342910 has first digit != last digit.
 * @author Gregory Morse
 */
public class A344157 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344157() {
    super(A342910.words(), Condition.DIFFERENT_ENDS);
  }
}
