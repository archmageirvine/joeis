package irvine.oeis.a217;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A217197 Primes p such that p-3 is the greatest semiprime less than p.
 * @author Gregory Morse
 */
public class A217197 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A217197() {
    super(1, p -> Predicates.SEMIPRIME.is(p.subtract(3))
      && !Predicates.SEMIPRIME.is(p.subtract(2)) && !Predicates.SEMIPRIME.is(p.subtract(1)));
  }
}
