package irvine.oeis.a191;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A191565 G.f. satisfies: A(A(x))^2 = A(x)^2 + 4*x^3.
 * @author Gregory Morse
 */
public class A191565 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Z b = RING.square(RING.substitute(f, f)).coeff(mN + 1);
      final Z c = RING.square(f).coeff(mN + 1).add(mN == 2 ? 4 : 0).subtract(b).divide2();
      mA.add(c);
    }
    return mA.get(mN);
  }
}
