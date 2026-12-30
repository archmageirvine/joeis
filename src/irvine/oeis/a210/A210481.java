package irvine.oeis.a210;

import irvine.oeis.prime.PrimePairCountSequence;

/**
 * A210481 Given n-th prime p, a(n) = number of primes of the form p * q - 2 where q is any prime &lt; p.
 * @author Gregory Morse
 */
public class A210481 extends PrimePairCountSequence {

  /** Construct the sequence. */
  public A210481() {
    super(1, (p, q) -> p * q - 2);
  }
}
