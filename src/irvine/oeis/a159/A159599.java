package irvine.oeis.a159;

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
 * A159599 E.g.f.: A(x) = exp( Sum_{n&gt;=1} [ D^n exp(x) ]^n/n ), where differential operator D = x*d/dx.
 * @author Gregory Morse
 */
public class A159599 extends Sequence0 {

  private final List<Series<Q>> mPowers = new ArrayList<>();
  private final List<Q> mLog = new ArrayList<>();
  private final List<Q> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ONE);
      return Z.ONE;
    }
    mPowers.add(SeriesRing.SQ.pow(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long j) {
        return new Q(Z.valueOf(j + 1).pow(n), Functions.FACTORIAL.z(j + 1));
      }
    }, n));
    Q log = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      log = log.add(mPowers.get(k - 1).coeff(n - k).divide(k));
    }
    mLog.add(log.multiply(n));
    Q sum = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mLog.get(k - 1).multiply(mA.get(n - k)));
    }
    mA.add(sum.divide(n));
    return sum.multiply(Functions.FACTORIAL.z(n - 1)).toZ();
  }
}
