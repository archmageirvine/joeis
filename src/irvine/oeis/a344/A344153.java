package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344153 Numbers k such that #0's &gt; #1's in the k-th word in A342910.
 * @author Gregory Morse
 */
public class A344153 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344153() {
    super(A342910.words(), Condition.MORE_ZEROES);
  }
}
