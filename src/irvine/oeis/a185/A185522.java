package irvine.oeis.a185;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A185522 a(n) equals the coefficient of x^n in the (n-1)-th iteration of x*(1+x)/(1-x) for n&gt;=1.
 * @author Gregory Morse
 */
public class A185522 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Series<Z>> mIterates = new ArrayList<>();
  private final int mShift;
  private int mN = 0;

  protected A185522(final int shift) {
    mShift = shift;
    mIterates.add(RING.x());
  }

  /** Construct the sequence. */
  public A185522() {
    this(-1);
  }

  @Override
  public Z next() {
    ++mN;
    while (mIterates.size() <= mN + mShift) {
      final Series<Z> f = mIterates.get(mIterates.size() - 1);
      mIterates.add(RING.cache(RING.divide(RING.add(f, RING.square(f)), RING.subtract(RING.one(), f))));
    }
    return mIterates.get(mN + mShift).coeff(mN);
  }
}
