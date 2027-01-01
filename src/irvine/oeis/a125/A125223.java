package irvine.oeis.a125;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A125223 a(n) = Sum_{k=0..n-1} C(n-1,k)* [x^(n-k-1)] A(x)^(k+1) for n&gt;0, with a(0)=1.
 * @author Gregory Morse
 */
public class A125223 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.add(RING.one(), RING.shift(f, 1));
      final Z c = RING.multiply(f, RING.pow(g, mN - 1)).coeff(mN - 1);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
