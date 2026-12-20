package irvine.oeis.a005;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005403 Number of protruded partitions of n with largest part at most 2.
 * @author Sean A. Irvine
 */
public class A005403 extends IntegerGfSequence {

  private static Series<Q> gf(final int degree) {
    final Series<Q> a = SQ.subtract(SQ.one(), SQ.x());
    Series<Q> den = SQ.one();
    for (int k = 1; k <= degree; ++k) {
      den = SQ.multiply(den, SQ.add(SQ.subtract(a, SQ.monomial(k)), SQ.monomial(2L * k + 1)));
    }
    return SQ.divide(SQ.pow(a, degree), den);
  }

  protected A005403(final int degree) {
    super(1, gf(degree));
  }

  /** Construct the sequence. */
  public A005403() {
    this(2);
  }
}
