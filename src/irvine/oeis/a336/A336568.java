package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A336568 Numbers that are not a product of two numbers each having distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336568 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336568() {
    super(1, n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (Predicates.DISTINCT_EXPONENTS.is(d) && Predicates.DISTINCT_EXPONENTS.is(n / d.longValue())) {
          return false;
        }
      }
      return true;
    });
  }
}
