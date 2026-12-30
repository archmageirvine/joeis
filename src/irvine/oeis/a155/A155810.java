package irvine.oeis.a155;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A155810 Triangle, read by rows, where g.f.: A(x,y) = exp( Sum_{n&gt;=1} (2^n + y)^n * x^n/n ) is a power series in x and y with integer coefficients.
 * @author Gregory Morse
 */
public class A155810 extends Triangle {

  private final Z mBase;

  protected A155810(final int base) {
    super(0);
    mBase = Z.valueOf(base);
  }

  /** Construct the sequence. */
  public A155810() {
    this(2);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Logarithmic derivative with respect to x.
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      for (int i = Math.max(0, k - n + j); i <= Math.min(j, k); ++i) {
        sum = sum.add(get(n - j, k - i).multiply(Binomial.binomial(j, i)).multiply(mBase.pow((long) j * (j - i))));
      }
    }
    return sum.divide(n);
  }
}
