package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Self-referential products of dilations of a unit series.
 * @author Gregory Morse
 */
public class DilatedProductSequence extends Sequence0 {
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mDerivative = new ArrayList<>(List.of(Z.ZERO));
  private final boolean mReciprocal;
  private final LogDerivativeTransform mProduct;
  private int mN = -1;

  /**
   * Construct either A = 1/(1 - x*Product A(x^k), k &gt;= 1)
   * or A = x + Product A(x^k), k &gt;= 2.
   * @param reciprocal true for the reciprocal equation
   */
  protected DilatedProductSequence(final boolean reciprocal) {
    mReciprocal = reciprocal;
    mProduct = new LogDerivativeTransform(new LambdaSequence(1, j -> {
      final int n = Math.toIntExact(j);
      Z total = Z.ZERO;
      for (int k = mReciprocal ? 1 : 2; k <= n; ++k) {
        if (n % k == 0) {
          total = total.add(mDerivative.get(n / k).multiply(k));
        }
      }
      return total;
    }));
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z result;
    if (mReciprocal) {
      result = Z.ZERO;
      for (int j = 0; j < mN; ++j) {
        result = result.add(mProduct.a(j).multiply(mA.get(mN - j - 1)));
      }
    } else {
      result = mN == 1 ? Z.ONE : mProduct.a(mN);
    }
    Z log = result.multiply(mN);
    for (int j = 1; j < mN; ++j) {
      log = log.subtract(mA.get(j).multiply(mDerivative.get(mN - j)));
    }
    mDerivative.add(log);
    mA.add(result);
    return result;
  }
}
