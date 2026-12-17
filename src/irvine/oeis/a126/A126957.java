package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.oeis.base.DistinctDigitSequence;

/**
 * A126957 Numbers n with all digits distinct, no 0 or 1 digits and such that n is divisible by the product of its digits.
 * @author Georg Fischer
 */
public class A126957 extends DistinctDigitSequence {

  /** Construct the sequence. */
  public A126957() {
    super("23456789", n -> n % Functions.DIGIT_PRODUCT.l(n) == 0);
  }
}
