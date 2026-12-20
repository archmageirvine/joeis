package irvine.oeis.a397;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A397210 Number of rooted unlabeled 7-gonal cacti having n blocks.
 * @author Sean A. Irvine
 */
public class A397210 extends EulerTransform {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mBlocks;

  protected A397210(final int... sizes) {
    super(0);
    mPreTerms = new Z[] {Z.ONE};
    final Series<Z> trees = new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return n == 0 ? Z.ONE : mBs.get((int) n);
      }
    };
    final Series<Z> pairs = RING.substitute(trees, 2);
    Series<Z> blocks = RING.zero();
    for (final int size : sizes) {
      // Identify the two orientations of a polygon incident with the root.
      final Series<Z> fixed = RING.pow(pairs, (size - 1) / 2);
      blocks = RING.add(blocks, RING.add(RING.pow(trees, size - 1), (size & 1) == 0 ? RING.multiply(trees, fixed) : fixed));
    }
    mBlocks = blocks;
  }

  /** Construct the sequence. */
  public A397210() {
    this(7);
  }

  @Override
  protected Z advance() {
    return mBlocks.coeff(mN - 1).divide2();
  }
}
