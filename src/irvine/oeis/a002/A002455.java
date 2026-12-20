package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A002455 Central factorial numbers: unsigned 1st subdiagonal of A182867.
 * @author Sean A. Irvine
 */
public class A002455 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A002455(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A002455() {
    super(0);
  }

  private final Series<Q> mSeries = SeriesParser.parse("asin(x)^4/24");
  private int mN = 0;

  @Override
  public Z next() {
    mN += 2;
    return mSeries.coeff(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
