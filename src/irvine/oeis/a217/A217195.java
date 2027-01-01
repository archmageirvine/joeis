package irvine.oeis.a217;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A217195 Primes p such that p-2 is the greatest semiprime less than p.
 * @author Gregory Morse
 */
public class A217195 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A217195() {
    super(1, p -> Predicates.SEMIPRIME.is(p.subtract(2)) && !Predicates.SEMIPRIME.is(p.subtract(1)));
  }
}
