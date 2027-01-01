package irvine.oeis.a094;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A094600 G.f. satisfies: a(2*n) equals coefficient of x^n in A(x)^(n+1) and a(2*n+1) equals coefficient of x^(n+1) in A(x)^(n+1), for n&gt;=0, with a(0)=1.
 * @author Gregory Morse
 */
public class A094600 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE, Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Z c = RING.pow(f, mN / 2 + 1).coeff((mN + 1) / 2);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
