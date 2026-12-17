package irvine.oeis.gf;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Coefficients of the quotient of two ordinary generating functions.
 * @author Gregory Morse
 */
public class SeriesQuotientSequence extends AbstractSequence {

  private final Series<Q> mQuotient;
  private long mN = -1;

  /**
   * Construct the sequence, treating the first term of each input as its constant term.
   * @param offset first index
   * @param numerator numerator coefficients
   * @param denominator denominator coefficients
   */
  public SeriesQuotientSequence(final int offset, final Sequence numerator, final Sequence denominator) {
    super(offset);
    mQuotient = SeriesRing.SQ.divide(Series.create(numerator), Series.create(denominator));
  }

  @Override
  public Z next() {
    return mQuotient.coeff(++mN).toZ();
  }
}
