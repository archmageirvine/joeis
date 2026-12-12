package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.Sequence1;

/**
 * A204043 Circle Gaussian integer factorial, product of all Gaussian integers except 0 having an absolute value less than or equal to n.
 * @author Gregory Morse
 */
public class A204043 extends Sequence1 {

  private Zi mProduct = Zi.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    for (long a = 1; a <= mN; ++a) {
      final long lower = (mN - 1) * (mN - 1) - a * a;
      final long upper = mN * mN - a * a;
      for (long b = lower < 0 ? 0 : Functions.SQRT.l(lower) + 1; b <= Functions.SQRT.l(upper); ++b) {
        mProduct = mProduct.multiply(new Zi(a, b).pow(4)).negate();
      }
    }
    return mProduct.re();
  }
}
