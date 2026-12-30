package irvine.oeis.a178;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A178618 Triangle T(n,k) with the coefficient [x^k] of the series (1-x)^(n+1) * Sum_{j&gt;=0} binomial(n+3*j,3*j)*x^j, in row n, column k.
 * @author Gregory Morse
 */
public class A178618 extends BaseTriangle {

  private final int mStride;

  protected A178618(final int stride) {
    super(0, 0, 0, n -> (n + 1) * (stride - 1) / stride + 1);
    mStride = stride;
  }

  /** Construct the sequence. */
  public A178618() {
    this(3);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Coefficient of x^(stride*k) in (1 + x + ... + x^(stride-1))^(n+1).
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(n + 1, j).multiply(Binomial.binomial(n + (long) mStride * (k - j), n)));
    }
    return sum;
  }
}
