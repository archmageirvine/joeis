package irvine.oeis.a216;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A216712 G.f.: A(x) = 1 + x*A(x)^3 / ( A(-x)*A(I*x)*A(-I*x) ), where I^2 = -1.
 * @author Gregory Morse
 */
public class A216712 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> b = RING.substitute(f, RING.negate(RING.x()));
      final Series<Z> g = RING.multiply(f, b);
      final List<Z> coeffs = new ArrayList<>();
      for (int k = 0; k < mN; ++k) {
        coeffs.add((k & 2) == 0 ? g.coeff(k) : g.coeff(k).negate());
      }
      final Z c = RING.divide(RING.pow(f, 3), RING.multiply(b, RING.create(coeffs))).coeff(mN - 1);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
