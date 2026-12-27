package irvine.oeis.a359;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A359076 Numbers that have at least two proper divisors with an equal sum of digits.
 * @author Gregory Morse
 */
public class A359076 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A359076() {
    super(1, 1, n -> DivisorDigitFunctions.equalDigitSums(n, true));
  }
}
