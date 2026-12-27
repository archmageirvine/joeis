package irvine.oeis.a338;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A338864 Triangle T(n,k) defined by Sum_{k=1..n} T(n,k)*u^k*x^n/n! = Product_{j&gt;0} ( exp(x^j/(1 - x^j)) )^u.
 * @author Gregory Morse
 */
public class A338864 extends BaseTriangle {

  private final Function1 mSigma;

  protected A338864(final Function1 sigma) {
    super(1, 1, 1);
    mSigma = sigma;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 1) {
      return Functions.FACTORIAL.z(n).multiply(mSigma.z(n));
    }
    // Select the block containing label 1 in the exponential formula.
    Z sum = Z.ZERO;
    for (int j = 1; j <= n - k + 1; ++j) {
      sum = sum.add(Functions.BINOMIAL.z(n - 1, j - 1).multiply(get(j - 1, 0)).multiply(get(n - j - 1, k - 2)));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A338864() {
    this(Functions.SIGMA0);
  }
}
