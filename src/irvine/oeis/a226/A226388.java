package irvine.oeis.a226;

import java.util.function.LongUnaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226388 Number of n-permutations such that all cycle lengths have a common divisor &gt;= 2.
 * @author Gregory Morse
 */
public class A226388 extends LambdaSequence {

  protected A226388(final int step, final LongUnaryOperator weight) {
    super(0, n -> {
      final long m = step * n;
      Z sum = Z.ZERO;
      if (m > 0) {
        for (final Z d : Jaguar.factor(m).divisors()) {
          final long k = d.longValueExact();
          final long w = weight.applyAsLong(k);
          if (w != 0) {
            // All cycle lengths divisible by k: EGF (1-x^k)^(-1/k).
            Z t = Functions.FACTORIAL.z(m);
            for (long j = k; j <= m; j += k) {
              t = t.divide(j).multiply(j - k + 1);
            }
            sum = sum.add(t.multiply(w));
          }
        }
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A226388() {
    this(1, k -> k == 1 ? 0 : -Functions.MOBIUS.l(k));
  }
}
