package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A179486 G.f. A(x) satisfies A(x) = x + A(A(x)^3) where A(x) = Sum_{n&gt;=1} a(n)*x^(2*n-1).
 * @author Gregory Morse
 */
public class A179486 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE, Z.ZERO));
  private int mN = -1;

  @Override
  public Z next() {
    mN += 2;
    if (mN >= 3) {
      final Series<Z> f = RING.create(mA);
      final Z c = RING.substitute(f, RING.pow(f, 3)).coeff(mN);
      mA.add(c);
      mA.add(Z.ZERO);
    }
    return mA.get(mN);
  }
}
