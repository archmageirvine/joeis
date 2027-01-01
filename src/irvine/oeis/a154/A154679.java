package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A154679 Primes p such that the sum of digits of p+2 is a composite number.
 * @author Gregory Morse
 */
public class A154679 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A154679() {
    super(1, p -> Predicates.COMPOSITE.is(Functions.DIGIT_SUM.l(p.add(2))));
  }
}
