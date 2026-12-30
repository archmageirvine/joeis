package irvine.oeis.a230;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A230317 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n/n! * Product_{k=1..n} A(k*x).
 * @author Gregory Morse
 */
public class A230317 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>();
  private final List<Series<Q>> mProducts = new ArrayList<>();
  private final boolean mRoots;

  /**
   * Construct the series.
   * @param roots take the kth root of each factor A(k*x)
   */
  protected A230317(final boolean roots) {
    mRoots = roots;
  }

  /** Construct the sequence. */
  public A230317() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ONE);
      mProducts.add(SQ.one());
      return Z.ONE;
    }
    final Series<Q> factor = new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long j) {
        return j < 0 ? Q.ZERO : mA.get(Math.toIntExact(j)).multiply(Z.valueOf(n).pow(j));
      }
    };
    mProducts.add(SQ.multiply(mProducts.get(n - 1), mRoots ? SQ.powE(factor, new Q(1, n)) : factor));
    Q sum = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mProducts.get(k).coeff(n - k).divide(Functions.FACTORIAL.z(k)));
    }
    mA.add(sum);
    return sum.multiply(Functions.FACTORIAL.z(n)).toZ();
  }
}
