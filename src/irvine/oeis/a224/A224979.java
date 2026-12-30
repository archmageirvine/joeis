package irvine.oeis.a224;

import irvine.oeis.prime.PrimePairCountSequence;

/**
 * A224979 Number of primes of the form p-q+1 where q is any prime &lt; p = prime(n).
 * @author Gregory Morse
 */
public class A224979 extends PrimePairCountSequence {

  /** Construct the sequence. */
  public A224979() {
    super(1, (p, q) -> p - q + 1);
  }
}
