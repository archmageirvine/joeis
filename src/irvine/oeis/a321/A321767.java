package irvine.oeis.a321;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A321767 Reverse runs of nonzero digits in ternary expansion of n and convert back to decimal.
 * @author Gregory Morse
 */
public class A321767 extends LambdaSequence {

  /** Construct the sequence. */
  public A321767() {
    super(0, n -> TernaryDigitTransform.reverseRuns(n));
  }
}
