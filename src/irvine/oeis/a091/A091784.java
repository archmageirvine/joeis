package irvine.oeis.a091;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A091784 Numbers n with digits in nondecreasing order such that sum of the reciprocal of digits is an integer.
 * @author Gregory Morse
 */
public class A091784 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A091784() {
    super(1, false, false, "123456789", (digits, sum, product) -> DigitMultisetSelector.reciprocalIntegral(digits));
  }
}
