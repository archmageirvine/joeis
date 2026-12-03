package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344952 Numbers k such that #0's &gt; #1's in the k-th word in A341258.
 * @author Gregory Morse
 */
public class A344952 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344952() {
    super(A341258.words(), Condition.MORE_ZEROES);
  }
}
