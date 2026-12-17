package irvine.oeis.gf;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Coefficients starting at degree one of the compositional inverse of an ordinary generating function.
 * @author Gregory Morse
 */
public class SeriesReversionSequence extends AbstractSequence {

  private final Series<Q> mInverse;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param sequence input coefficients starting with the linear coefficient (one)
   */
  public SeriesReversionSequence(final int offset, final Sequence sequence) {
    super(offset);
    mInverse = SeriesRing.SQ.reversion(SeriesRing.SQ.shift(Series.create(sequence), 1));
  }

  @Override
  public Z next() {
    return mInverse.coeff(++mN).toZ();
  }
}
