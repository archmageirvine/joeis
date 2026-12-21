package irvine.oeis.a107;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A107438 Primes p such that 7*p+2 or 2*p+7 is prime.
 * @author Gregory Morse
 */
public class A107438 extends FilterSequence {

  /** Construct the sequence. */
  public A107438() {
    super(1, new A000040(), p -> p.multiply(7).add(2).isProbablePrime() || p.multiply2().add(7).isProbablePrime());
  }
}
