package irvine.oeis.a321;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A321726 Reverse each run of nonzero digits in ternary expansion of n and convert back to decimal.
 * @author Gregory Morse
 */
public class A321726 extends LambdaSequence {

  /** Construct the sequence. */
  public A321726() {
    super(0, n -> TernaryDigitTransform.reverseBlocks(n, false, '0', false));
  }
}
