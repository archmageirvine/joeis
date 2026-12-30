package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336424 Number of factorizations of n where each factor belongs to A130091 (numbers with distinct prime multiplicities).
 * @author Gregory Morse
 */
public class A336424 extends LambdaSequence {

  /** Construct the sequence. */
  public A336424() {
    super(1, n -> count(n, 2));
  }

  private static Z count(final long n, final long min) {
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.longValue() >= min && Predicates.DISTINCT_EXPONENTS.is(d)) {
        sum = sum.add(count(n / d.longValue(), d.longValue()));
      }
    }
    return sum;
  }
}
