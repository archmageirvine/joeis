package irvine.oeis.a125;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A125222 a(n) = Sum_{k=0..n} C(n,k)* [x^(n-k)] A(x)^k for n&gt;0, with a(0)=1.
 * @author Gregory Morse
 */
public class A125222 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Z c = RING.pow(RING.add(RING.one(), RING.shift(f, 1)), mN).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
