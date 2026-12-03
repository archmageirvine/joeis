package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344152 Numbers k such that #0's &lt; #1's in the k-th word in A342910.
 * @author Gregory Morse
 */
public class A344152 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344152() {
    super(A342910.words(), Condition.MORE_ONES);
  }
}
