package irvine.oeis.gf;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * A sequence defined by (the numerators of) an ordinary generating function.
 * @author Sean A. Irvine
 */
public class GfSequence extends AbstractSequence implements DirectSequence {

  // Make ring easily available to subclasses
  protected static final SeriesRing<Q> SQ = SeriesRing.SQ;
  protected long mN;
  private final long mStep;
  private final Series<Q> mSeries;

  /**
   * Construct a sequence from an ordinary generating function.
   * @param offset first valid term has this index
   * @param step increment to apply
   * @param gf the generating function
   */
  public GfSequence(final int offset, final long step, final Series<Q> gf) {
    super(offset);
    mN = offset - 1L;
    mStep = step;
    mSeries = gf;
  }

  /**
   * Construct a sequence from an ordinary generating function.
   * @param offset first valid term has this index
   * @param gf the generating function
   */
  public GfSequence(final int offset, final Series<Q> gf) {
    this(offset, 1, gf);
  }

  /**
   * Construct a sequence from an ordinary generating function.
   * @param offset first valid term has this index
   * @param step increment to apply
   * @param gf the generating function
   */
  public GfSequence(final int offset, final long step, final String gf) {
    this(offset, step, SeriesParser.parse(gf));
  }

  /**
   * Construct a sequence from an ordinary generating function.
   * @param offset first valid term has this index
   * @param gf the generating function
   */
  public GfSequence(final int offset, final String gf) {
    this(offset, 1, gf);
  }

  /**
   * Return the series underlying this sequence.
   * @return the series
   */
  public Series<Q> s() {
    return mSeries;
  }

  /**
   * Map a sequence index to the corresponding series coefficient.
   * @param n sequence index
   * @return coefficient index
   */
  protected long coefficientIndex(final long n) {
    return Math.multiplyExact(n, mStep);
  }

  /**
   * Return the <code>n</code>th term of this sequence as a rational.
   * @param n term number
   * @return term value
   */
  protected Q q(final long n) {
    return mSeries.coeff(coefficientIndex(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    return q(n).num();
  }
}
