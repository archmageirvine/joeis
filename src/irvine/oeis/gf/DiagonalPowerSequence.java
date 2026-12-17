package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of an ordinary or exponential generating function A with
 * A(0) = 1 and [x^n] A^p = b + c [x^(n-1)] A^p, where p, b and c depend on n.
 * @author Gregory Morse
 */
public class DiagonalPowerSequence extends Sequence0 {

  private final boolean mEgf;
  private final Z mLinear;
  private final UnaryOperator<Z> mPower;
  private final UnaryOperator<Z> mTarget;
  private final UnaryOperator<Z> mScale;
  private final List<Z> mA = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();

  /**
   * Construct the series.
   * @param egf use exponential coefficients
   * @param linear coefficient of x
   * @param power exponent p
   * @param target constant b
   * @param scale multiplier c
   */
  protected DiagonalPowerSequence(final boolean egf, final long linear, final UnaryOperator<Z> power, final UnaryOperator<Z> target, final UnaryOperator<Z> scale) {
    mEgf = egf;
    mLinear = Z.valueOf(linear);
    mPower = power;
    mTarget = target;
    mScale = scale;
  }

  // Cache the convolution weights for A'/A, with the highest term omitted.
  private Z product(final Z[] f, final int k) {
    Z sum = Z.ZERO;
    final Z[] row = mRows.get(k);
    for (int i = 1; i < k; ++i) {
      sum = sum.add(row[i].multiply(f[k - i]));
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      mRows.add(null);
      return Z.ONE;
    }
    final Z[] row = new Z[n + 1];
    mRows.add(row);
    for (int i = 1; i < n; ++i) {
      final Z log = mRows.get(i)[i];
      row[i] = mEgf ? Binomial.binomial(n - 1, i - 1).multiply(log) : log;
    }
    final Z known = product(mA.toArray(new Z[0]), n);
    Z a = mLinear;
    if (n > 1) {
      final Z index = Z.valueOf(n);
      final Z p = mPower.apply(index);
      // For F = A^p, F' = p F (A'/A). Use the same weights at each degree.
      final Z[] f = new Z[n];
      f[0] = Z.ONE;
      for (int k = 1; k < n; ++k) {
        final Z value = product(f, k).add(mRows.get(k)[k]).multiply(p);
        f[k] = mEgf ? value : value.divide(k);
      }
      final Z target = mTarget.apply(index).add(mScale.apply(index).multiply(f[n - 1]).multiply(mEgf ? n : 1));
      final Z rhs = target.multiply(mEgf ? 1 : n).add(known.subtract(product(f, n)).multiply(p));
      final Z[] qr = rhs.divideAndRemainder(p.multiply(mEgf ? 1 : n));
      if (!qr[1].isZero()) {
        throw new ArithmeticException();
      }
      a = qr[0];
    }
    row[n] = a.multiply(mEgf ? 1 : n).subtract(known);
    mA.add(a);
    return a;
  }
}
