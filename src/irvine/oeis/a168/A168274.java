package irvine.oeis.a168;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A168274 Primes p such that 10*p^3 + 1 is prime.
 * @author Gregory Morse
 */
public class A168274 extends FilterSequence {

  /** Construct the sequence. */
  public A168274() {
    super(1, new A000040(), k -> k.pow(3).multiply(10).add(1).isPrime());
  }
}
