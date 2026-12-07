package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344159 Numbers k such that the k-th word in A342910 starts with 0 and ends with 1.
 * @author Gregory Morse
 */
public class A344159 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344159() {
    super(A342910.words(), Condition.ZERO_TO_ONE);
  }
}
