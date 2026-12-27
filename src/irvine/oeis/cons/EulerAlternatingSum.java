package irvine.oeis.cons;

import java.util.ArrayList;
import java.util.function.BiFunction;
import java.util.function.LongFunction;

import irvine.math.cr.CR;
import irvine.math.q.HarmonicSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Decimal digits of an alternating sum accelerated by Euler's transformation.
 * @author Gregory Morse
 */
public class EulerAlternatingSum extends DecimalExpansionSequence {

  private static CR sum(final long start, final LongFunction<Q> term) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        // After n differences the remainder is the integral of
        // ((1-x)/2)^n / (1+x) against the moment measure.
        final int guard = Integer.SIZE + 2;
        final int n = Math.max(guard, guard - precision);
        final Z unit = Z.ONE.shiftLeft(n);
        Z weight = unit;
        Z binomial = Z.ONE;
        Z sum = Z.ZERO;
        for (int k = 0; k < n; ++k) {
          // Weight before division by 2^n is sum_{j>k} binomial(n,j).
          weight = weight.subtract(binomial);
          final Q t = term.apply(start + k);
          final Z v = weight.multiply(t.num()).divide(t.den());
          sum = (k & 1) == 0 ? sum.add(v) : sum.subtract(v);
          binomial = binomial.multiply(n - k).divide(k + 1);
        }
        // Fewer than 2^31 units lost to division, plus at most 8 for the tail.
        return scale(sum, -n - precision);
      }
    };
  }

  /**
   * Construct the expansion. After the first term the summands before
   * alternating signs must be moments on [0,1] of a signed measure
   * of total variation at most 8. The first term has positive sign.
   * @param offset decimal offset
   * @param start initial summation index
   * @param term rational summand before alternation
   */
  protected EulerAlternatingSum(final int offset, final long start, final LongFunction<Q> term) {
    super(offset, CR.valueOf(term.apply(start)).subtract(sum(start + 1, term)).abs());
  }

  private static LongFunction<Q> harmonics(final int order) {
    final HarmonicSequence h = new HarmonicSequence(order);
    final ArrayList<Q> values = new ArrayList<>();
    values.add(Q.ZERO);
    return k -> {
      while (values.size() <= k) {
        values.add(h.nextQ());
      }
      return values.get(Math.toIntExact(k));
    };
  }

  /**
   * Construct an alternating sum involving generalized harmonic numbers.
   * @param offset decimal offset
   * @param start initial summation index
   * @param order harmonic order
   * @param term summand as a function of the index and harmonic numbers
   */
  protected EulerAlternatingSum(final int offset, final long start, final int order, final BiFunction<Long, LongFunction<Q>, Q> term) {
    this(offset, start, harmonics(order), term);
  }

  private EulerAlternatingSum(final int offset, final long start, final LongFunction<Q> h, final BiFunction<Long, LongFunction<Q>, Q> term) {
    this(offset, start, k -> term.apply(k, h));
  }
}
