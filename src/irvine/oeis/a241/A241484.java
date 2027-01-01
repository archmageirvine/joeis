package irvine.oeis.a241;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A241484 Primes p such that p+2 and p+4 are semiprime.
 * @author Gregory Morse
 */
public class A241484 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A241484() {
    super(1, p -> Predicates.SEMIPRIME.is(p.add(2)) && Predicates.SEMIPRIME.is(p.add(4)));
  }
}
