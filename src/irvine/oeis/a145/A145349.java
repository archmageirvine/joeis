package irvine.oeis.a145;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A145349 G.f. satisfies: A(x/A(x)^3) = 1 + x*A(x).
 * @author Gregory Morse
 */
public class A145349 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  private final int mPower;

  protected A145349(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A145349() {
    this(4);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.reversion(RING.divide(RING.x(), RING.pow(f, 3)));
      final Z c = RING.pow(RING.substitute(f, g), mPower).coeff(mN - 1);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
