package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A225863 Primes for which both sum and product of digits are nonprimes.
 * @author Gregory Morse
 */
public class A225863 extends FilterSequence {

  /** Construct the sequence. */
  public A225863() {
    super(1, new A000040(), n -> !Functions.DIGIT_SUM.z(n).isProbablePrime() && !Functions.DIGIT_PRODUCT.z(n).isProbablePrime());
  }
}
