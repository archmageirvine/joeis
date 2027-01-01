package irvine.oeis.a255;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A255564 Primes having in binary representation a nonprime number of 1's.
 * @author Gregory Morse
 */
public class A255564 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A255564() {
    super(1, p -> !Predicates.PRIME.is(p.bitCount()));
  }
}
