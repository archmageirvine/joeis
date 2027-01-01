package irvine.oeis.a177;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A177406 G.f. satisfies: A(x) = x + A( 27*A(x)^6 )^(1/3).
 * @author Gregory Morse
 */
public class A177406 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ZERO, Q.ONE));
  private int mN = 0;

  private final int mPower;

  protected A177406(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A177406() {
    this(3);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final Series<Q> g = RING.multiply(RING.square(f), new Q(mPower));
      final Series<Q> h = RING.substitute(RING.shift(f, -1), RING.pow(g, mPower));
      final Q c = RING.multiply(g, RING.powE(h, new Q(1, mPower))).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN).toZ();
  }
}
