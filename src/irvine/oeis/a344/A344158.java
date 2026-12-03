package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344158 Numbers k such that the k-th word in A342910 starts with 0 and ends with 0.
 * @author Gregory Morse
 */
public class A344158 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344158() {
    super(A342910.words(), Condition.ZERO_TO_ZERO);
  }
}
