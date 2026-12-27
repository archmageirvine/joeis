package irvine.oeis.a036;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;

/**
 * A036364 Number of free n-ominoes with cell centers determining n-2 space (proper dimension n-2).
 * @author Sean A. Irvine
 */
public class A036364 extends A000081 {

  /*
                                                                                  5                 2      2 2
          3             2          4         2    2         2 2        4    8 B(x)     8 (B(x) + B(x )) B(x )
    4 B(x)  + 4 B(x) B(x ) + 5 B(x)  + 2 B(x)  B(x ) + 7 B(x )  + 2 B(x ) + -------- + -----------------------
                                                                            1 - B(x)                 2
                                                                                              1 - B(x )
   */

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mB = rootedTrees();
  private final Series<Z> mB2 = SERIES.substitute(mB, 2);
  private final Series<Z> mB4 = SERIES.substitute(mB, 4);
  private final Series<Z> mB2p2 = SERIES.square(mB2);
  private final Series<Z> mBp2 = SERIES.square(mB);
  private final Series<Z> mBp3 = SERIES.multiply(mBp2, mB);
  private final Series<Z> mBp4 = SERIES.square(mBp2);
  private final Series<Z> mMixed = SERIES.multiply(mB, mB2);
  private final Series<Z> mMixed2 = SERIES.multiply(mBp2, mB2);
  private final Series<Z> mA = SERIES.divide(SERIES.multiply(SERIES.add(mB, mB2), mB2p2), SERIES.subtract(SERIES.one(), mB2));
  private final Series<Z> mC = SERIES.divide(SERIES.multiply(mBp4, mB), SERIES.subtract(SERIES.one(), mB));

  {
    setOffset(3);
    for (int k = 0; k < 3; ++k) {
      super.next();
    }
  }

  @Override
  public Z next() {
    final int n = size();
    super.next();
    return mBp3.coeff(n).multiply(4)
      .add(mMixed.coeff(n).multiply(4))
      .add(mBp4.coeff(n).multiply(5))
      .add(mMixed2.coeff(n).multiply2())
      .add(mB2p2.coeff(n).multiply(7))
      .add(mB4.coeff(n).multiply2())
      .divide(8).add(mA.coeff(n)).add(mC.coeff(n));
  }
}
