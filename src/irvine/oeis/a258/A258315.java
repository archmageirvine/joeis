package irvine.oeis.a258;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A258315 G.f. C(x) satisfies: C(x) = 1 + 2*x*A(x)*B(x) where A(x) = B(x)*C(x) and  B(x) = 1 + x*A(x)*C(x).
 * @author Gregory Morse
 */
public class A258315 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> b = RING.inverse(RING.subtract(RING.one(), RING.shift(RING.square(f), 1)));
      final Z c = RING.multiply(f, RING.square(b)).coeff(mN - 1).multiply2();
      mA.add(c);
    }
    return mA.get(mN);
  }
}
