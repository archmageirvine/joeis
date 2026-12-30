package irvine.oeis.a300;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A300194 Coefficients of non-constant terms of a Calabi-Yau modular form attached to 4-dimensional Dwork family.
 * @author Gregory Morse
 */
public class A300194 extends Sequence1 {

  private static final SeriesRing<Q> R = SeriesRing.SQ;
  private static final int[] SCALE = {720, -216, -504, -144, -144, -46656, -72, -3024};
  private final List<List<Q>> mT = new ArrayList<>();
  private final int mIndex;
  private int mN = 0;

  /**
   * Construct one component of the four-dimensional Dwork family.
   * @param index one-based component
   */
  protected A300194(final int index) {
    mIndex = index - 1;
    // Normalize the eight coordinates by 36, -1, -36, -6, -72, 36^6, 36, -7776.
    int i = 0;
    for (final int slope : new int[] {720, -1944, -5544, -2304, -6480, 46656, -504, -21168}) {
      mT.add(new ArrayList<>(List.of(i++ == 5 ? Q.ZERO : Q.ONE, new Q(slope))));
    }
  }

  /** Construct the sequence. */
  public A300194() {
    this(1);
  }

  private Series<Q> t(final int i) {
    return R.create(List.copyOf(mT.get(i)));
  }

  private void update(final int i, final Series<Q> s) {
    mT.get(i).set(mN, s.coeff(mN).divide(6L * mN));
  }

  private void step() {
    final Series<Q> x = t(0);
    final Series<Q> y = t(1);
    final Series<Q> z = t(2);
    final Series<Q> u = t(3);
    final Series<Q> v = t(4);
    final Series<Q> h = t(6);
    final Series<Q> f = t(7);
    final Series<Q> b = R.cache(R.divide(R.multiply(z, f), R.subtract(R.pow(x, 6), t(5))));
    final Series<Q> c = R.cache(R.multiply(z, b));
    update(0, R.subtract(R.multiply(x, y), z));
    update(1, R.subtract(R.multiply(y, y), R.multiply(c, u)));
    update(2, R.multiply(R.subtract(R.multiply(y, z), R.multiply(c, v)), Q.THREE));
    update(3, R.subtract(R.multiply(y, u), R.multiply(c, h)));
    final Series<Q> d = R.add(R.multiply(R.pow(x, 4), new Q(5, 6)), R.multiply(R.pow(v, 2), new Q(3, 2)));
    update(4, R.subtract(R.add(R.multiply(R.multiply(y, v), Q.TWO), R.divide(R.multiply(z, u), Q.THREE)), R.multiply(b, d)));
    update(6, R.divide(R.subtract(R.pow(u, 2), R.pow(x, 2)), Q.TWO));
    update(7, R.multiply(R.subtract(R.multiply(y, f), R.multiply(R.pow(x, 5), b)), Q.THREE));
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      for (final List<Q> a : mT) {
        a.add(Q.ZERO);
      }
      // q*w' = y*w with w(0) = 0. Once w is known the remaining
      // seven-dimensional Jacobian is nilpotent, so seven sweeps are exact.
      mT.get(5).set(mN, R.multiply(t(1), t(5)).coeff(mN).divide(mN - 1));
      for (int k = 0; k < 7; ++k) {
        step();
      }
    }
    return mT.get(mIndex).get(mN).divide(SCALE[mIndex]).toZ();
  }
}
