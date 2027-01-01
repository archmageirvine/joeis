package irvine.oeis.a341;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A341960 G.f. A(x) satisfies: A(x) = Product_{n&gt;=0} (1-x^(5*n+1)*A(x)) * (1-x^(5*n+4)*A(x)) / ( (1-x^(5*n+2)*A(x)) * (1-x^(5*n+3)*A(x)) ).
 * @author Gregory Morse
 */
public class A341960 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Series<Z> g = RING.one();
      for (int k = 1; k <= mN; ++k) {
        final Series<Z> h = RING.subtract(RING.one(), RING.shift(f, k));
        switch (k % 5) {
          case 1:
          case 4:
            g = RING.cache(RING.multiply(g, h));
            break;
          case 2:
          case 3:
            g = RING.divide(g, h);
            break;
          default:
            break;
        }
      }
      final Z c = g.coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
