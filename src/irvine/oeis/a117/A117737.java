package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A117737 Numbers such that the (positive) difference between the sum of the digits and the product of the digits is a prime number.
 * @author Gregory Morse
 */
public class A117737 extends FilterSequence {

  /** Construct the sequence. */
  public A117737() {
    super(1, new A000027(), n -> Functions.DIGIT_SUM.z(n).subtract(Functions.DIGIT_PRODUCT.z(n)).abs().isProbablePrime());
  }
}
