package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a307.A307714;

/**
 * A225864 Composite numbers for which both sum and product of digits are primes.
 * @author Gregory Morse
 */
public class A225864 extends FilterSequence {

  /** Construct the sequence. */
  public A225864() {
    super(1, new A307714(), n -> !n.isProbablePrime() && !Functions.DIGIT_PRODUCT.z(n).isOne() && Functions.DIGIT_SUM.z(n).isProbablePrime());
  }
}
