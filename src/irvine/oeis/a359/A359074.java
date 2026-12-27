package irvine.oeis.a359;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A359074 Numbers that have at least two divisors with an equal sum of digits.
 * @author Gregory Morse
 */
public class A359074 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A359074() {
    super(1, 1, n -> DivisorDigitFunctions.equalDigitSums(n, false));
  }
}
