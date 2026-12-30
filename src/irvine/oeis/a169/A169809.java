package irvine.oeis.a169;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002712;
import irvine.oeis.a146.A146305;

/**
 * A169809 Array T(n,k) read by antidiagonals: T(n,k) is the number of [n,k]-triangulations in the plane that have reflection symmetry, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A169809 extends Sequence0 {

  // Brown, Enumeration of triangulations of the disk, Section III.
  // Extract columns of Andrew Howroyd's generating function in A169808.
  private static final SeriesRing<Q> R = SeriesRing.SQ;
  private final A146305 mRooted = new A146305();
  private final Series<Q> mA = R.shift(Series.create((Sequence) new A002712()), 1);
  private final Series<Q> mB = R.add(R.one(), mA);
  private final Series<Q> mC = R.add(R.one(), mB);
  private final Series<Q> mLinear = R.multiply(R.shift(mA, 1), mB);
  private final Series<Q> mQuadratic = R.subtract(R.multiply(mA, R.square(mB)), R.multiply(R.shift(mB, 1), Q.TWO));
  private final List<Series<Q>> mD = new ArrayList<>();
  private final List<Series<Q>> mT = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  /** Construct the sequence. */
  public A169809() {
    mD.add(R.one());
  }

  private Series<Q> convolution(final List<Series<Q>> terms, final int n) {
    Series<Q> sum = R.zero();
    for (int k = 0; k <= n; k += 2) {
      sum = R.add(sum, R.multiply(mD.get(k), terms.get(n - k)));
    }
    return sum;
  }

  private Series<Q> column(final int m) {
    // D = 1 + y^2 D_rooted(x^2,y^2).
    if ((m & 1) == 0) {
      mD.add(R.zero());
    } else {
      mD.add(R.substitute(Series.create(new Sequence0() {
        private int mIndex = -1;

        @Override
        public Z next() {
          return mRooted.brownD(++mIndex, m / 2);
        }
      }), 2));
    }
    // Equate coefficients of y^(m+1), leaving 2*x^2*B*T_m on the left.
    Series<Q> rhs = R.add(R.shift(R.multiply(mA, mD.get(m + 1)), 2), R.multiply(R.multiply(mLinear, mD.get(m)), Q.TWO));
    if (m == 1) {
      rhs = R.add(rhs, mA);
    }
    if (m >= 1) {
      rhs = R.add(rhs, R.multiply(mQuadratic, mD.get(m - 1)));
    }
    rhs = R.subtract(rhs, R.multiply(mC, convolution(mD, m - 3)));
    rhs = R.divide(rhs, Q.TWO);
    if (m >= 2) {
      rhs = R.add(rhs, R.subtract(R.multiply(mB, mT.get(m - 2)), mD.get(m - 2)));
      rhs = R.subtract(rhs, R.shift(R.multiply(mC, convolution(mT, m - 2)), 1));
    }
    return R.divide(R.shift(rhs, -2), mB);
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mT.add(column(++mN));
      mK = 0;
    }
    return mT.get(mN - mK).coeff(mK).toZ();
  }
}
