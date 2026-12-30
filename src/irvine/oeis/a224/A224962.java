package irvine.oeis.a224;

import irvine.oeis.prime.PrimePairCountSequence;

/**
 * A224962 a(n) = number of primes of the form p*q+(p+q) where p = prime(n) and q is any prime &lt; p.
 * @author Gregory Morse
 */
public class A224962 extends PrimePairCountSequence {

  /** Construct the sequence. */
  public A224962() {
    super(1, (p, q) -> p * q + p + q);
  }
}
