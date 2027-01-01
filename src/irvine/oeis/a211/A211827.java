package irvine.oeis.a211;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A211827 G.f. satisfies: A(x) = x + x^2 * A'(A(x)).
 * @author Gregory Morse
 */
public class A211827 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Z c = RING.substitute(RING.diff(f), f).coeff(mN - 2);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
