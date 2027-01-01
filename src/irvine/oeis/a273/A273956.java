package irvine.oeis.a273;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A273956 G.f. A(x) satisfies: A(x - x/(1-x)*A(x)) = x.
 * @author Gregory Morse
 */
public class A273956 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  private final Z mSign;

  protected A273956(final Z sign) {
    mSign = sign;
  }

  /** Construct the sequence. */
  public A273956() {
    this(Z.NEG_ONE);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.divide(RING.shift(f, 1), RING.onePlusXToTheN(mSign, 1));
      final Z c = RING.reversion(RING.subtract(RING.x(), g)).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
