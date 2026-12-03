package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344154 Numbers k such that the k-th word in A342910 ends with 0.
 * @author Gregory Morse
 */
public class A344154 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344154() {
    super(A342910.words(), Condition.END_ZERO);
  }
}
