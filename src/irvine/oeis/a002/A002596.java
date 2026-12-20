package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A002596 Numerators in expansion of sqrt(1+x). Absolute values give numerators in expansion of sqrt(1-x).
 * @author Sean A. Irvine
 */
public class A002596 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A002596(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A002596() {
    super(0);
  }

  private final Series<Q> mSeries = SeriesParser.parse("sqrt(1+x)");
  private int mN = -1;

  @Override
  public Z next() {
    return mSeries.coeff(++mN).num();
  }
}
