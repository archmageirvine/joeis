package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A280933 Expansion of Product_{k&gt;=2} (1 + x^(Fibonacci(k)^2)).
 * @author Gregory Morse
 */
public class A280933 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;
  private int mK = 2;
  private long mNext = 1;
  private Series<Z> mProduct = RING.one();

  @Override
  public Z next() {
    if (++mN == mNext) {
      mProduct = RING.multiply(mProduct, RING.onePlusXToTheN(mN));
      mNext = Functions.FIBONACCI.z(++mK).square().longValueExact();
    }
    return mProduct.coeff(mN);
  }
}
