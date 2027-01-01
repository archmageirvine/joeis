package irvine.oeis.a194;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A194043 G.f. satisfies: A(x) = Sum_{n&gt;=0} q^(n*(n+1)/2) where q = x*A(x)^8.
 * @author Gregory Morse
 */
public class A194043 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  private final int mPower;
  private final int mOuter;

  protected A194043(final int power, final int outer) {
    mPower = power;
    mOuter = outer;
  }

  /** Construct the sequence. */
  public A194043() {
    this(8, 1);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> q = RING.shift(RING.pow(f, mPower), 1);
      Series<Z> sum = RING.one();
      for (long k = 1; k * (k + 1) / 2 <= mN; ++k) {
        sum = RING.add(sum, RING.pow(q, k * (k + 1) / 2));
      }
      final Z c = RING.pow(sum, mOuter).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
