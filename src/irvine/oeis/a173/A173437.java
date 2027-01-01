package irvine.oeis.a173;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A173437 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} A(x)^(n(n+1)/2)/x^(n(n-1)/2).
 * @author Gregory Morse
 */
public class A173437 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  private final boolean mSquare;

  protected A173437(final boolean square) {
    mSquare = square;
  }

  /** Construct the sequence. */
  public A173437() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.inverse(RING.shift(RING.reversion(f), -1));
      Z c = Z.ZERO;
      for (int k = 2; k <= mN; ++k) {
        final long e = (long) k * (k - 1);
        c = c.add(RING.pow(g, mSquare ? e : e / 2).coeff(mN - k));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
