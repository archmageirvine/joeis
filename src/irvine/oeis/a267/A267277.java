package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A267277 Zeroless primes p such that p*(product of digits of p)+(sum of digits of p) is also prime.
 * @author Gregory Morse
 */
public class A267277 extends FilterSequence {

  /** Construct the sequence. */
  public A267277() {
    super(1, new A000040(), n -> !Functions.DIGIT_PRODUCT.z(n).isZero() && n.multiply(Functions.DIGIT_PRODUCT.z(n)).add(Functions.DIGIT_SUM.z(n)).isProbablePrime());
  }
}
