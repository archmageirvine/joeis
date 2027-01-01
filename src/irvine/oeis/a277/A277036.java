package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277036 G.f.: Sum_{n&gt;=0} exp(-n * 2^n * x) * [ Sum_{k&gt;=1} k^n * 2^(n*k) * x^k / k! ]^n.
 * @author Gregory Morse
 */
public class A277036 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int m = 1; m <= mN; ++m) {
      final Z[] s = new Z[m + 1];
      for (int k = 0; k <= m; ++k) {
        s[k] = Functions.STIRLING2.z(m, k).shiftLeft((long) m * k);
      }
      final Series<Z> f = RING.create(s);
      sum = sum.add(RING.pow(f, m).coeff(mN));
    }
    return sum;
  }
}
