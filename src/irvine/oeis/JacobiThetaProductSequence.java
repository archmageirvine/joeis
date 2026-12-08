package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntToLongFunction;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * Coefficients of products of Jacobi theta functions at integer dilations.
 * @author Gregory Morse
 */
public class JacobiThetaProductSequence extends EulerTransform {

  /**
   * Expand the product of theta functions using its Euler exponents.
   * @param theta3 powers of theta_3, indexed by dilation
   * @param theta4 powers of theta_4, indexed by dilation
   * @param root take this root of the product (constant term 1)
   */
  protected JacobiThetaProductSequence(final IntToLongFunction theta3, final IntToLongFunction theta4, final int root) {
    super(new LambdaSequence(1, n -> exponent(Math.toIntExact(n), theta3, theta4, root)), 1);
  }

  private static Z exponent(final int n, final IntToLongFunction theta3, final IntToLongFunction theta4, final int root) {
    long result = 0;
    for (final Z divisor : Jaguar.factor(n).divisors()) {
      final int d = divisor.intValueExact();
      final int q = n / d;
      // Jacobi's triple product, replacing 1 + x^j by (1 - x^(2*j))/(1 - x^j).
      final int c3 = (q & 1) != 0 ? 2 : (q & 3) == 0 ? -1 : -3;
      final int c4 = (q & 1) != 0 ? -2 : -1;
      result += c3 * theta3.applyAsLong(d) + c4 * theta4.applyAsLong(d);
    }
    if (result % root != 0) {
      throw new ArithmeticException("Nonintegral Euler exponent");
    }
    return Z.valueOf(result / root);
  }

  /**
   * Extract a coefficient of a finite product over the divisors of k.
   * @param n degree
   * @param k positive divisor parameter
   * @return the coefficient of q^n in the product of theta_3(q^d) for d dividing k
   */
  public static Z divisorProduct(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z[] a = new Z[n + 1];
    Arrays.fill(a, Z.ZERO);
    a[0] = Z.ONE;
    for (final Z divisor : Jaguar.factor(k).divisors()) {
      final int d = divisor.intValueExact();
      for (int j = n; j >= d; --j) {
        Z sum = Z.ZERO;
        for (int t = 1; (long) d * t * t <= j; ++t) {
          sum = sum.add(a[j - d * t * t]);
        }
        a[j] = a[j].add(sum.multiply2());
      }
    }
    return a[n];
  }
}
