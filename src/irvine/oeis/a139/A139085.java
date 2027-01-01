package irvine.oeis.a139;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A139085 G.f. satisfies: 2*A(x) = 3*x + x^2 - Series_Reversion( A(x) ).
 * @author Gregory Morse
 */
public class A139085 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE, Z.ONE));
  private int mN = 0;

  private final int mFactor;

  protected A139085(final int factor) {
    mFactor = factor;
  }

  /** Construct the sequence. */
  public A139085() {
    this(-1);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 3) {
      final Series<Z> f = RING.create(mA);
      final Z c = RING.reversion(f).coeff(mN).multiply(mFactor);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
