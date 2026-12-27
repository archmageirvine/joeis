package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A234021 Numbers with digits in nondecreasing order such that sum of squares of digits is a prime.
 * @author Gregory Morse
 */
public class A234021 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A234021() {
    super(1, false, false, "123456789", (digits, sum, product) -> Z.valueOf(DigitMultisetSelector.squareSum(digits)).isPrime());
  }
}
