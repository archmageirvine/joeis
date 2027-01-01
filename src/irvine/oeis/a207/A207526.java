package irvine.oeis.a207;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A207526 Primes p such that p-2 or p+2 are semiprimes.
 * @author Gregory Morse
 */
public class A207526 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A207526() {
    super(1, p -> Predicates.SEMIPRIME.is(p.subtract(2)) || Predicates.SEMIPRIME.is(p.add(2)));
  }
}
