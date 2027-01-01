package irvine.oeis.a107;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A107100 Numerators of coefficients in g.f. that satisfies: [x^n] A(x)^(1/n) = 0 for all n&gt;1, with a(0)=a(1)=1.
 * @author Gregory Morse
 */
public class A107100 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE, Q.ONE));
  private final boolean mDenominator;
  private int mN = -1;

  protected A107100(final boolean denominator) {
    mDenominator = denominator;
  }

  /** Construct the sequence. */
  public A107100() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN >= mA.size()) {
      // The new coefficient contributes linearly with factor 1/n.
      final Series<Q> f = RING.powE(RING.create(mA), new Q(1, mN));
      mA.add(f.coeff(mN).multiply(-mN));
    }
    return mDenominator ? mA.get(mN).den() : mA.get(mN).num();
  }
}
