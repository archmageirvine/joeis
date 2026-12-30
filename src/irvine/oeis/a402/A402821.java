package irvine.oeis.a402;

import irvine.oeis.a110.A110240;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402821 Excess of 0's over 1's among the rightmost n+1 cells on the n-th row of the Rule 30, when it is started from a single 1-cell at generation 0.
 * @author Gregory Morse
 */
public class A402821 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402821() {
    super(0, new A110240(), A402820::excess);
  }
}
