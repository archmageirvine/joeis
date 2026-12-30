package irvine.oeis.a224;

import irvine.oeis.prime.PrimePairCountSequence;

/**
 * A224748 Given n-th prime p, a(n) = number of primes of the form p + q - 1 where q is any prime &lt; p.
 * @author Gregory Morse
 */
public class A224748 extends PrimePairCountSequence {

  /** Construct the sequence. */
  public A224748() {
    super(1, (p, q) -> p + q - 1);
  }
}
