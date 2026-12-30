package irvine.oeis.a162;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A162286 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum_{d|n} A(n*x/d)^d/d]*x^n ).
 * @author Gregory Morse
 */
public class A162286 extends Sequence0 {

  protected static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Series<Z>> mTerms = new ArrayList<>();
  private final Series<Z> mSeries = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return n < 0 ? Z.ZERO : mA.get(Math.toIntExact(n));
    }
  };
  private final BiFunction<Long, Series<Z>, Series<Z>> mTerm;

  /**
   * Solve log A = Sum x^k F(k,A)/k over positive k.
   * @param term function F
   */
  protected A162286(final BiFunction<Long, Series<Z>, Series<Z>> term) {
    mTerm = term;
  }

  /**
   * Construct the divisor sum.
   * @param dyadic include the factor 2^d in the argument
   */
  protected A162286(final boolean dyadic) {
    this((k, s) -> {
      Series<Z> sum = RING.zero();
      for (long d = 1; d <= k; ++d) {
        if (k % d == 0) {
          final Z scale = Z.valueOf(k / d).shiftLeft(dyadic ? d : 0);
          final Series<Z> t = RING.hadamardMultiply(s, RING.inverse(RING.oneMinusXToTheN(scale, 1)));
          sum = RING.add(sum, RING.multiply(RING.pow(t, d), Z.valueOf(k / d)));
        }
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A162286() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    mTerms.add(mTerm.apply((long) n, mSeries));
    Q log = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      log = log.add(new Q(mTerms.get(k - 1).coeff(n - k), k));
    }
    mLog.add(log.multiply(n).toZ());
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mLog.get(k - 1).multiply(mA.get(n - k)));
    }
    final Z a = sum.divide(n);
    mA.add(a);
    return a;
  }
}
