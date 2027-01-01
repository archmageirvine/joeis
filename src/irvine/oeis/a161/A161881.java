package irvine.oeis.a161;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A161881 a(n) = Sum_{k=0..n-1} {[x^k] A(x)^(n-k)} * {[x^(n-k-1)] A(x)^(k+1)} for n&gt;0, with a(0)=1, where g.f. A(x) = Sum_{n&gt;=0} a(n)*x^n.
 * @author Gregory Morse
 */
public class A161881 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Z c = Z.ZERO;
      for (int k = 0; k < mN; ++k) {
        final Z u = RING.pow(f, mN - k).coeff(k);
        final Z v = RING.pow(f, k + 1).coeff(mN - k - 1);
        c = c.add(u.multiply(v));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
