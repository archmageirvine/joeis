package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A207293 Primes p whose digit sum s(p) is also prime but whose iterated digit sum s(s(p)) is not prime.
 * @author Gregory Morse
 */
public class A207293 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A207293() {
    super(1, p -> {
      final long s = Functions.DIGIT_SUM.l(p);
      return Predicates.PRIME.is(s) && !Predicates.PRIME.is(Functions.DIGIT_SUM.l(s));
    });
  }
}
