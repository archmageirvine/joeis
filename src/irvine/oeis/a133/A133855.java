package irvine.oeis.a133;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A133855 Primes p such that p-1 and p+1 are abundant numbers.
 * @author Gregory Morse
 */
public class A133855 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A133855() {
    super(1, p -> Predicates.ABUNDANT.is(p.subtract(1)) && Predicates.ABUNDANT.is(p.add(1)));
  }
}
