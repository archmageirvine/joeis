package irvine.oeis.a115;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A115395 Primes p such that p+-6 are semiprimes.
 * @author Gregory Morse
 */
public class A115395 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A115395() {
    super(1, p -> p.compareTo(Z.valueOf(6)) > 0 && Predicates.SEMIPRIME.is(p.add(6)) && Predicates.SEMIPRIME.is(p.subtract(6)));
  }
}
