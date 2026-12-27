package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A333955 Numbers k with digits in nondecreasing order and each digit greater than 1 such that the iterated product of digits of k is a prime.
 * @author Gregory Morse
 */
public class A333955 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A333955() {
    super(1, false, false, "23456789", (digits, sum, product) -> Z.valueOf(Functions.DIGIT_PRODUCT_ROOT.l(10, product)).isPrime());
  }
}
