package irvine.oeis.a214;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A214374 G.f. satisfies: A(x) = 1 + x*A(x)^3*A(-x)*A(I*x)*A(-I*x).
 * @author Gregory Morse
 */
public class A214374 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  private final boolean mDivide;

  protected A214374(final boolean divide) {
    mDivide = divide;
  }

  /** Construct the sequence. */
  public A214374() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      // A(i*x) A(-i*x) is the even series A(x) A(-x) with alternating signs.
      final Series<Z> b = RING.multiply(f, RING.substitute(f, RING.negate(RING.x())));
      final List<Z> v = new ArrayList<>();
      for (int k = 0; k < mN; ++k) {
        v.add((k & 2) == 0 ? b.coeff(k) : b.coeff(k).negate());
      }
      final Series<Z> g = RING.pow(f, 3);
      final Series<Z> h = RING.create(v);
      final Z c = (mDivide ? RING.divide(g, h) : RING.multiply(RING.multiply(g, RING.substitute(f, RING.negate(RING.x()))), h)).coeff(mN - 1);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
