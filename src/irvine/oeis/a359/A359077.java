package irvine.oeis.a359;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A359077 Numbers that do not have two proper divisors with an equal sum of digits.
 * @author Gregory Morse
 */
public class A359077 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A359077() {
    super(1, 1, n -> !DivisorDigitFunctions.equalDigitSums(n, true));
  }
}
