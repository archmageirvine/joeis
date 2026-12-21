package irvine.oeis.a399;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.a397.A397210;
import irvine.oeis.graph.CactusPolygons;

/**
 * A399366 Number of unlabeled cacti with blocks of sizes 5 and 6, having n blocks.
 * @author Gregory Morse
 */
public class A399366 extends A397210 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mCorrection;

  /** Construct the sequence. */
  public A399366() {
    this(5, 6);
  }

  /** Construct for the specified polygon sizes. */
  protected A399366(final int... sizes) {
    super(sizes);
    setOffset(1);
    super.next();
    final Series<Z> rooted = new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return n == 0 ? Z.ONE : mBs.get(Math.toIntExact(n));
      }
    };
    Series<Z> sum = RING.zero();
    for (final int k : sizes) {
      sum = RING.add(sum, CactusPolygons.correction(rooted, k));
    }
    mCorrection = sum;
  }

  @Override
  public Z next() {
    return super.next().add(mCorrection.coeff(mN - 1));
  }
}
