package irvine.oeis.a191;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A191557 G.f. satisfies: A(A(x))^2 = x^2 + 4*A(x)^3.
 * @author Gregory Morse
 */
public class A191557 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Z b = RING.square(RING.substitute(f, f)).coeff(mN + 1);
      final Z c = RING.pow(f, 3).coeff(mN + 1).multiply(4).subtract(b).divide(4);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
