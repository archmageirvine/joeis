package irvine.oeis.a248;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A248602 Primes p such that p^3 - 6 is prime.
 * @author Gregory Morse
 */
public class A248602 extends FilterSequence {

  /** Construct the sequence. */
  public A248602() {
    super(1, new A000040(), k -> k.pow(3).subtract(6).isPrime());
  }
}
