package irvine.oeis.a178;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;
import irvine.oeis.recur.PeriodicSequence;

/**
 * A178963 E.g.f.: (3+2*sqrt(3)*exp(x/2)*sin(sqrt(3)*x/2))/(exp(-x)+2*exp(x/2)*cos(sqrt(3)*x/2)).
 * @author Sean A. Irvine
 */
public class A178963 extends EgfSequence {

  // The numerator is 1 plus the nonconstant residue classes of the
  // alternating exponential series, and the denominator uses multiples of k.
  protected A178963(final int k) {
    super(0, gf(k));
  }

  private static Series<Q> gf(final int k) {
    final long[] num = new long[2 * k];
    final long[] den = new long[2 * k];
    den[0] = 1;
    den[k] = -1;
    for (int j = 1; j < k; ++j) {
      num[j] = 1;
      num[k + j] = -1;
    }
    return SQ.divide(SQ.add(SQ.one(), Series.createEgf(new PeriodicSequence(num))), Series.createEgf(new PeriodicSequence(den)));
  }

  /** Construct the sequence. */
  public A178963() {
    this(3);
  }
}
