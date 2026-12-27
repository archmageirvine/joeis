package irvine.oeis.a227;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A227362 Distinct digits of n arranged in decreasing order.
 * @author Gregory Morse
 */
public class A227362 extends LambdaSequence {

  /** Construct the sequence. */
  public A227362() {
    super(0, DigitSetRows::descendingDigits);
  }
}
