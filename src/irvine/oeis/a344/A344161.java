package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344161 Numbers k such that the k-th word in A342910 starts with 1 and ends with 1.
 * @author Gregory Morse
 */
public class A344161 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344161() {
    super(A342910.words(), Condition.ONE_TO_ONE);
  }
}
