package irvine.oeis.a232;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A232116 Primes such that the sum of each nonzero digit raised to itself is prime.
 * @author Gregory Morse
 */
public class A232116 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A232116() {
    super(1, p -> Predicates.PRIME.is(p.toString().chars().filter(c -> c != '0').mapToLong(c -> Z.valueOf(c - '0').pow(c - '0').longValue()).sum()));
  }
}
