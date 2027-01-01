package irvine.oeis.a206;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A206637 G.f. satisfies: A(x) = Sum_{n&gt;=0} 2^n*A(x)^n * x^(n^2) / Product_{k=1..n} (1 - 2*x^k)*(1 - x^k*A(x)).
 * @author Gregory Morse
 */
public class A206637 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  private final int mScale;

  protected A206637(final int scale) {
    mScale = scale;
  }

  /** Construct the sequence. */
  public A206637() {
    this(2);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Series<Z> g = f;
      Z c = Z.ZERO;
      for (int k = 1; k <= mN; ++k) {
        g = RING.divide(mScale == 1 ? RING.multiply(g, f) : RING.multiply(g, Z.valueOf(mScale)), RING.subtract(RING.one(), RING.shift(f, k)));
        c = c.add(g.coeff(mN - k));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
