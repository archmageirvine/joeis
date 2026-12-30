package irvine.oeis.a224;

import irvine.oeis.prime.PrimePairCountSequence;

/**
 * A224908 Given n-th prime p, a(n)=number of primes of the form p+q+1 where q is any prime &lt; p.
 * @author Gregory Morse
 */
public class A224908 extends PrimePairCountSequence {

  /** Construct the sequence. */
  public A224908() {
    super(1, (p, q) -> p + q + 1);
  }
}
