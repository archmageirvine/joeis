package irvine.oeis.a350;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A350587 Expansion of Product_{k&gt;=1} (1-x^k/Product_{j=1..k} (1-x^j)).
 * @author Gregory Morse
 */
public class A350587 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;
  private Series<Z> mDen = RING.one();
  private Series<Z> mProduct = RING.one();

  @Override
  public Z next() {
    if (++mN > 0) {
      mDen = RING.multiply(mDen, RING.oneMinusXToTheN(mN));
      mProduct = RING.multiply(mProduct, RING.subtract(RING.one(), RING.divide(RING.monomial(mN), mDen)));
    }
    return mProduct.coeff(mN);
  }
}
