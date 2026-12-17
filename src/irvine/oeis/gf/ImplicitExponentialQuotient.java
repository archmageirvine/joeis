package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Ordinary series A with [x^n] exp(u(n) B(x)) / A(x)^v(n) = 0 for n &gt; 1.
 * Here B is x A^p or the integral of A^p with zero constant term.
 * @author Gregory Morse
 */
public class ImplicitExponentialQuotient extends Sequence0 {

  private final UnaryOperator<Z> mU;
  private final UnaryOperator<Z> mV;
  private final int mPower;
  private final boolean mIntegral;
  private final int mLinear;
  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();

  /**
   * Construct the series with constant coefficient 1.
   * @param u multiplier of B
   * @param v exponent of the denominator
   * @param power exponent of A in B or its derivative
   * @param integral use the integral instead of multiplication by x
   * @param linear coefficient of x in A
   */
  protected ImplicitExponentialQuotient(final UnaryOperator<Z> u, final UnaryOperator<Z> v, final int power, final boolean integral, final int linear) {
    mU = u;
    mV = v;
    mPower = power;
    mIntegral = integral;
    mLinear = linear;
  }

  private Z exactDivide(final Z numerator, final Z denominator) {
    final Z[] qr = numerator.divideAndRemainder(denominator);
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    return qr[0];
  }

  private Z coefficient(final int n, final Z known) {
    final Z u = mU.apply(Z.valueOf(n));
    final Z v = mV.apply(Z.valueOf(n));
    // Logarithmic derivative of F = exp(u B) / A^v with a(n) temporarily zero.
    final Z[] derivative = new Z[n + 1];
    for (int i = 1; i <= n; ++i) {
      final Z b = mB.get(i - 1).multiply(mIntegral ? 1 : i);
      derivative[i] = u.multiply(b).subtract(v.multiply(i == n ? known : mLog.get(i)));
    }
    // f[k] = k! [x^k] F. Accumulate the falling factorials by Horner's rule.
    final Z[] f = ScaledExponential.coefficients(derivative);
    // Restoring a(n) changes [x^n] F by -v a(n).
    return exactDivide(f[n], Functions.FACTORIAL.z(n).multiply(v));
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      mLog.add(Z.ZERO);
      mB.add(Z.ONE);
      return Z.ONE;
    }
    // mLog stores x A'/A, mB stores A^p.
    Z known = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      known = known.subtract(mLog.get(k).multiply(mA.get(n - k)));
    }
    final Z a = n == 1 ? Z.valueOf(mLinear) : coefficient(n, known);
    mA.add(a);
    mLog.add(known.add(a.multiply(n)));
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mLog.get(k).multiply(mB.get(n - k)));
    }
    mB.add(exactDivide(sum.multiply(mPower), Z.valueOf(n)));
    return a;
  }
}
