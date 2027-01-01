package irvine.oeis.a117;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A117328 Primes p such that p +- 4 are semiprimes.
 * @author Gregory Morse
 */
public class A117328 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A117328() {
    super(1, p -> p.compareTo(Z.valueOf(4)) > 0 && Predicates.SEMIPRIME.is(p.add(4)) && Predicates.SEMIPRIME.is(p.subtract(4)));
  }
}
