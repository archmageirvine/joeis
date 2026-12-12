package irvine.oeis;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * Counts compositions with a bounded number of parts from a specified set.
 * @author Gregory Morse
 */
public class FixedPartComposition extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mGf;
  private long mN = -1;

  /**
   * Construct the counts of ordered parts.
   * @param parts strictly increasing sequence of positive part sizes
   * @param maxParts maximum number of parts
   */
  protected FixedPartComposition(final Sequence parts, final int maxParts) {
    final Series<Z> part = RING.cache(Series.toZ(Series.create(new CharacteristicFunction(0, parts, true, 0))));
    // Horner form of 1 + P(x) + ... + P(x)^maxParts.
    Series<Z> sum = RING.one();
    for (int k = 0; k < maxParts; ++k) {
      sum = RING.cache(RING.add(RING.one(), RING.multiply(part, sum)));
    }
    mGf = sum;
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN);
  }
}
