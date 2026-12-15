package irvine.oeis;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * Coefficients of a continued fraction with monomial numerators.
 * @author Gregory Morse
 */
public class MonomialContinuedFraction extends MemoryFunctionInt2Sequence<Z> {

  private final IntFunction<Z> mWeight;
  private final IntFunction<Z> mDegree;
  private int mN = -1;

  /**
   * Construct the series F(1), with F(j) = 1/(1 - w(j) x^d(j) F(j+1)).
   * @param weight signed weight w
   * @param degree positive exponent d
   */
  public MonomialContinuedFraction(final IntFunction<Z> weight, final IntFunction<Z> degree) {
    mWeight = weight;
    mDegree = degree;
  }

  @Override
  protected Z compute(final int n, final int j) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z d = mDegree.apply(j);
    if (d.signum() <= 0) {
      throw new IllegalArgumentException("Expected a positive exponent");
    }
    if (d.compareTo(Z.valueOf(n)) > 0) {
      return Z.ZERO;
    }
    // F(j) - 1 = w(j) x^d(j) F(j) F(j+1).
    final int m = n - d.intValueExact();
    Z sum = Z.ZERO;
    for (int i = 0; i <= m; ++i) {
      sum = sum.add(get(i, j).multiply(get(m - i, j + 1)));
    }
    return sum.multiply(mWeight.apply(j));
  }

  @Override
  public Z next() {
    return get(++mN, 1);
  }
}
