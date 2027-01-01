package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A207294 Primes p whose digit sum s(p) and iterated digit sum s(s(p)) are also prime.
 * @author Gregory Morse
 */
public class A207294 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A207294() {
    super(1, p -> {
      final long s = Functions.DIGIT_SUM.l(p);
      return Predicates.PRIME.is(s) && Predicates.PRIME.is(Functions.DIGIT_SUM.l(s));
    });
  }
}
