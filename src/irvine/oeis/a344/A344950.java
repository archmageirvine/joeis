package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344950 Numbers k such that #0's = #1's in the k-th word in A341258.
 * @author Gregory Morse
 */
public class A344950 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344950() {
    super(A341258.words(), Condition.BALANCED);
  }
}
