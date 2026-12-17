package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A(0) = 1 and [x^n] exp(u(n) x A(x)^p) (b(n) - v(n) A(x)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class ImplicitExponentialProduct extends Sequence0 {

  private final UnaryOperator<Z> mU;
  private final UnaryOperator<Z> mB;
  private final UnaryOperator<Z> mV;
  private final boolean mSquare;
  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mPower = new ArrayList<>();

  /**
   * Construct the series.
   * @param u scale in the exponential
   * @param b constant in the linear factor
   * @param v multiplier of A
   * @param square use p = 2 instead of p = 1
   */
  public ImplicitExponentialProduct(final UnaryOperator<Z> u, final UnaryOperator<Z> b, final UnaryOperator<Z> v, final boolean square) {
    mU = u;
    mB = b;
    mV = v;
    mSquare = square;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      mPower.add(Z.ONE);
      return Z.ONE;
    }
    final Z index = Z.valueOf(n);
    final Z u = mU.apply(index);
    final Z v = mV.apply(index);
    final Z[] d = new Z[n + 1];
    for (int k = 1; k <= n; ++k) {
      d[k] = mPower.get(k - 1).multiply(u).multiply(k);
    }
    final Z[] f = ScaledExponential.coefficients(d);
    // Convolve with the known nonconstant terms of A, scaling by n!.
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mA.get(n - k).multiply(f[k])).multiply(k + 1);
    }
    final Z rhs = mB.apply(index).subtract(v).multiply(f[n]).subtract(v.multiply(sum));
    final Z[] qr = rhs.divideAndRemainder(v.multiply(Functions.FACTORIAL.z(n)));
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    mA.add(qr[0]);
    if (mSquare) {
      Z square = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        square = square.add(mA.get(k).multiply(mA.get(n - k)));
      }
      mPower.add(square);
    } else {
      mPower.add(qr[0]);
    }
    return qr[0];
  }
}
