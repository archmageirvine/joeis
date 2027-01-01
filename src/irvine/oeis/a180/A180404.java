package irvine.oeis.a180;

import irvine.oeis.a091.A091367;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A180404 Primes p such that the sum of fifth power of their digits is a prime.
 * @author Gregory Morse
 */
public class A180404 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A180404() {
    super(1, p -> A091367.isPrimeSum(p, 5));
  }
}
