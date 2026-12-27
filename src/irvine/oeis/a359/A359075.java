package irvine.oeis.a359;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A359075 Numbers that do not have two divisors with an equal sum of digits.
 * @author Gregory Morse
 */
public class A359075 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A359075() {
    super(1, 1, n -> !DivisorDigitFunctions.equalDigitSums(n, false));
  }
}
