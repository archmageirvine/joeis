package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Coefficients of A(B(x)) = sum a(k) x^k W_k(x) + q x^2,
 * with A(0) = 0 and B(x) = x + c (A(x) - a(1) x).
 * @author Gregory Morse
 */
public class WeightedSelfComposition extends Sequence1 {

  private final List<Z[]> mPowers = new ArrayList<>();
  private final List<Z> mA = new ArrayList<>();
  private final BiFunction<Integer, Integer, Z> mWeight;
  private final int mLinear;
  private final int mScale;
  private final int mQuadratic;

  private WeightedSelfComposition(final int linear, final int scale, final int quadratic, final BiFunction<Integer, Integer, Z> weight) {
    mLinear = linear;
    mScale = scale;
    mQuadratic = quadratic;
    mWeight = weight;
    mA.add(Z.ZERO);
    mPowers.add(new Z[] {Z.ONE});
  }

  /**
   * Solve for B = A with a(1) = 1 and W_k(0) = 1.
   * @param weight maps k and j to [x^j] W_k(x)
   */
  protected WeightedSelfComposition(final BiFunction<Integer, Integer, Z> weight) {
    this(1, 1, 0, weight);
  }

  /**
   * Solve for A(B(x)) = a(1) x + q x^2.
   * @param linear coefficient a(1)
   * @param scale factor c
   * @param quadratic coefficient q
   */
  protected WeightedSelfComposition(final int linear, final int scale, final int quadratic) {
    this(linear, scale, quadratic, null);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    final Z[] row = new Z[n + 1];
    if (n == 1) {
      row[1] = Z.ONE;
      mPowers.add(row);
      mA.add(Z.valueOf(mLinear));
      return mA.get(1);
    }
    Z sum = n == 2 ? Z.valueOf(mQuadratic) : Z.ZERO;
    for (int k = 1; k < n; ++k) {
      if (mWeight != null) {
        sum = sum.add(mA.get(k).multiply(mWeight.apply(k, n - k)));
      }
      if (k > 1) {
        Z value = Z.ZERO;
        for (int i = 1; i <= n - k + 1; ++i) {
          value = value.add(mPowers.get(i)[1].multiply(mPowers.get(n - i)[k - 1]));
        }
        row[k] = value;
        sum = sum.subtract(mA.get(k).multiply(value));
      }
    }
    // A(B) contributes (1 + c a(1)) a(n); the weighted sum contributes a(n).
    final Z[] qr = sum.divideAndRemainder(Z.valueOf(mWeight == null ? 1L + (long) mScale * mLinear : 1));
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    row[1] = qr[0].multiply(mScale);
    row[n] = Z.ONE;
    mPowers.add(row);
    mA.add(qr[0]);
    return qr[0];
  }
}
