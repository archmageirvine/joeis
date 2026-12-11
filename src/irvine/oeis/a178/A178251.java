package irvine.oeis.a178;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A178251 Primes p such that p^3 - 2 is prime.
 * @author Gregory Morse
 */
public class A178251 extends FilterSequence {

  /** Construct the sequence. */
  public A178251() {
    super(1, new A000040(), k -> k.pow(3).subtract(2).isPrime());
  }
}
