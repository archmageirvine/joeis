package irvine.oeis.a321;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A321464 Reverse nonzero digits in ternary expansion of n and convert back to decimal.
 * @author Gregory Morse
 */
public class A321464 extends LambdaSequence {

  /** Construct the sequence. */
  public A321464() {
    super(0, n -> TernaryDigitTransform.reorder(n, TernaryDigitTransform.Order.REVERSE));
  }
}
