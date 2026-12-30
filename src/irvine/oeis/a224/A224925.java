package irvine.oeis.a224;

import irvine.oeis.prime.PrimePairCountSequence;

/**
 * A224925 a(n) = number of primes of the form p*q-(p+q) where p = prime(n) and q is any prime &lt; p.
 * @author Gregory Morse
 */
public class A224925 extends PrimePairCountSequence {

  /** Construct the sequence. */
  public A224925() {
    super(1, (p, q) -> p * q - (p + q));
  }
}
