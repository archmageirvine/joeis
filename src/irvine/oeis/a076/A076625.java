package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a075.A075733;

/**
 * A076625 Maximum of the absolute values of the coefficients of P(n,x) where P(n,x) = 4^(n-1)*Product_{k=0..n} (x - cos(k*Pi/n)^2).
 * @author Sean A. Irvine
 */
public class A076625 extends Sequence1 {

  private final A075733 mChebyshev = new A075733();
  private long mN = 0;

  @Override
  public Z next() {
    // P(n,x) = (x - 1) * ((-1)^n T_n(1 - 2x) - 1) / 2.
    ++mN;
    Z prev = mChebyshev.next().subtract((mN & 1) == 0 ? 1 : -1);
    Z max = prev.abs();
    for (long k = 1; k <= mN; ++k) {
      final Z c = mChebyshev.next();
      max = max.max(c.subtract(prev).abs());
      prev = c;
    }
    return max.max(prev.abs()).divide2();
  }
}
