package irvine.oeis.a053;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A053022 Number of subdiagonal directed diagonally-convex animals with given diagonal semiperimeter.
 * @author Sean A. Irvine
 */
public class A053022 extends Sequence2 {

  private final ArrayList<Z> mA = new ArrayList<>();
  private int mN = 1;

  {
    mA.add(Z.ZERO);
    mA.add(Z.ZERO);
  }

  private Z get(final int n) {
    return n < 0 || n >= mA.size() ? Z.ZERO : mA.get(n);
  }

  /**
   * Coefficient of x^degree in A(x)^power.
   * Uses memoized convolution.
   */
  private Z powerCoeff(final int degree, final int power, final Map<Long, Z> cache) {
    if (degree < 0 || degree < 2 * power) {
      return Z.ZERO;
    }
    if (power == 1) {
      return get(degree);
    }
    final long key = (((long) power) << 32) | degree;
    final Z old = cache.get(key);
    if (old != null) {
      return old;
    }
    Z sum = Z.ZERO;
    for (int i = 2; i <= degree - 2 * (power - 1) && i < mA.size(); ++i) {
      sum = sum.add(get(i).multiply(powerCoeff(degree - i, power - 1, cache)));
    }
    cache.put(key, sum);
    return sum;
  }

  @Override
  public Z next() {
    if (++mN <= 3) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Extract the coefficient of x^(n+4).
    final int d = mN + 4;
    final Map<Long, Z> cache = new HashMap<>();
    // A(x)^4
    Z sum = powerCoeff(d, 4, cache);
    // 2*x*(1-x+x^2)*A(x)^3
    sum = sum.add(powerCoeff(d - 1, 3, cache).subtract(powerCoeff(d - 2, 3, cache))
      .add(powerCoeff(d - 3, 3, cache)).multiply(Z.TWO));
    // x*(-1+3*x-7*x^2+5*x^3-2*x^4+x^5)*A(x)^2
    sum = sum.subtract(powerCoeff(d - 1, 2, cache))
      .add(powerCoeff(d - 2, 2, cache).multiply(3))
      .subtract(powerCoeff(d - 3, 2, cache).multiply(7))
      .add(powerCoeff(d - 4, 2, cache).multiply(5))
      .subtract(powerCoeff(d - 5, 2, cache).multiply(2))
      .add(powerCoeff(d - 6, 2, cache));
    // x^3*(2-5*x+6*x^2-3*x^3+2*x^4)*A(x)
    sum = sum.add(get(d - 3).multiply(2))
      .subtract(get(d - 4).multiply(5))
      .add(get(d - 5).multiply(6))
      .subtract(get(d - 6).multiply(3))
      .add(get(d - 7).multiply(2));
    // x^5*(-1+2*x-x^2+x^3)
    if (d == 8) {
      sum = sum.add(Z.ONE);
    }
    // The coefficient of a(n) in [x^(n+4)] is -1, using a(2)=a(3)=1.
    final Z result = sum;
    mA.add(result);
    return result;
  }
}
