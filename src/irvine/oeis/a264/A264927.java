package irvine.oeis.a264;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A264927 Terms satisfy: a(2*n) = b(n)^2 and a(2*n+1) = b(n)*b(n+1) for n&gt;=1 with a(0)=a(1)=1, where A(x)^2 = Sum_{n&gt;=0} b(n)*x^n and g.f. A(x) = Sum_{n&gt;=0} a(n)*x^n.
 * @author Gregory Morse
 */
public class A264927 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE, Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> b = RING.square(f);
      final Z c = b.coeff(mN / 2).multiply(b.coeff((mN + 1) / 2));
      mA.add(c);
    }
    return mA.get(mN);
  }
}
