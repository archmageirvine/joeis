package irvine.oeis.a224;

import irvine.oeis.prime.PrimePairCountSequence;

/**
 * A224961 a(n) = number of primes of the form p * q + 2 where p is the prime(n) and q is any prime &lt; p.
 * @author Gregory Morse
 */
public class A224961 extends PrimePairCountSequence {

  /** Construct the sequence. */
  public A224961() {
    super(1, (p, q) -> p * q + 2);
  }
}
