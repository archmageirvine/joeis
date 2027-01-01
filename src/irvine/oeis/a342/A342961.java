package irvine.oeis.a342;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A342961 Primes p such that p + the sum of its prime digits is prime.
 * @author Gregory Morse
 */
public class A342961 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A342961() {
    super(1, p -> p.add(p.toString().chars().filter(c -> Predicates.PRIME.is(c - '0')).map(c -> c - '0').sum()).isProbablePrime());
  }
}
