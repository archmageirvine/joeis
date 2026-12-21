package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A230029 Primes p such that f(f(p)) is prime, where f(x) = x^4-x^3-x^2-x-1.
 * @author Gregory Morse
 */
public class A230029 extends FilterSequence {

  private static Z f(final Z x) {
    return x.subtract(1).multiply(x).subtract(1).multiply(x).subtract(1).multiply(x).subtract(1);
  }

  /** Construct the sequence. */
  public A230029() {
    super(1, new A000040(), p -> f(f(p)).isProbablePrime());
  }
}
