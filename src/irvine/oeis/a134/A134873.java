package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A134873 Primes p with the property that the sum of the digits of the product of the digits of p is also a prime number.
 * @author Gregory Morse
 */
public class A134873 extends FilterSequence {

  /** Construct the sequence. */
  public A134873() {
    super(1, new A000040(), n -> Functions.DIGIT_SUM.z(Functions.DIGIT_PRODUCT.z(n)).isProbablePrime());
  }
}
