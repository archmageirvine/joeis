package irvine.oeis.a277;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277033 G.f. A(x) satisfies: A(x - A(-x)^2) = x + A(x)^2.
 * @author Gregory Morse
 */
public class A277033 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  private final boolean mSwap;

  protected A277033(final boolean swap) {
    mSwap = swap;
  }

  /** Construct the sequence. */
  public A277033() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.square(f);
      final Series<Z> h = RING.substitute(g, RING.negate(RING.x()));
      final Series<Z> inverse = RING.reversion(RING.subtract(RING.x(), mSwap ? g : h));
      final Z c = RING.substitute(RING.add(RING.x(), mSwap ? h : g), inverse).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
