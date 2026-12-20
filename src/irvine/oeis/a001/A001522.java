package irvine.oeis.a001;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000041;

/**
 * A001522 Number of n-stacks with strictly receding walls, or the number of Type A partitions of n in the sense of Auluck (1951).
 * @author Sean A. Irvine
 */
public class A001522 extends Sequence0 {

  private final Series<Q> mPartitions;
  private long mN = -1;

  protected A001522(final int power) {
    mPartitions = SeriesRing.SQ.pow(Series.create((Sequence) new A000041()), power);
  }

  /** Construct the sequence. */
  public A001522() {
    this(1);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (long k = 1, t = 1; t <= mN; t += ++k) {
      sum = sum.signedAdd((k & 1) != 0, mPartitions.coeff(mN - t).toZ());
    }
    return sum;
  }
}
