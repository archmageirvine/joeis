package irvine.oeis.a305;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A305734 Integers m such that m, m^2 and m^3 are all distinct-digit numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A305734 extends FiniteSequence {

  /** Construct the sequence. */
  public A305734() {
    super(1, FINITE, new Z[0]);
    // More than ten digits force repetition.
    for (long n = 0; n * n * n < 10000000000L; ++n) {
      if (Predicates.DISTINCT_DIGITS.is(10, n) && Predicates.DISTINCT_DIGITS.is(10, n * n) && Predicates.DISTINCT_DIGITS.is(10, n * n * n)) {
        add(Z.valueOf(n));
      }
    }
  }
}
