package irvine.oeis.a073;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008578;

/**
 * A073749 Numerators of the fractional coefficients of the square-root of the prime power series: sum_{n=0..inf} p_n x^n, where p_n is the n-th prime and p_0 is defined to be 1.
 * @author Sean A. Irvine
 */
public class A073749 extends Sequence0 {

  private final Series<Q> mS = SeriesRing.SQ.sqrt(Series.create((Sequence) new A008578()));
  private int mN = -1;

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    return select(mS.coeff(++mN));
  }
}
