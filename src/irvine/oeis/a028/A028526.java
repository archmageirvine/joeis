package irvine.oeis.a028;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000700;

/**
 * A028526 Character of extremal vertex operator algebra of rank 17/2.
 * @author Sean A. Irvine
 */
public class A028526 extends A000700 {

  private Series<Z> mGf;
  private int mN = -1;

  protected int twiceRank() {
    return 17;
  }

  static Series<Z> character(final int rank) {
    // Cancel the fractional powers of q before expanding the character.
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> f = Series.toZ(Series.create((Sequence) new A000700()));
    final Series<Z> t = ring.subtract(ring.pow(f, rank), ring.multiply(ring.shift(ring.pow(f, rank - 24), 1), Z.valueOf(rank)));
    if (rank < 32) {
      return t;
    }
    final Z c = Z.valueOf((long) rank * (47 - rank) / 2);
    return ring.subtract(t, ring.multiply(ring.shift(ring.pow(f, rank - 48), 2), c));
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    if (mGf == null) {
      mGf = character(twiceRank());
    }
    return mGf.coeff(n);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
