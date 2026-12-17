package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Coefficients of the logarithmic generating function Sum_{k &gt;= 1} F_k(x)^k/k,
 * where each F_k starts in degree one.
 * @author Gregory Morse
 */
public class LogarithmicPowerSum extends Sequence1 {

  private final BiFunction<Integer, Integer, Z> mCoefficient;
  private final List<Row> mRows = new ArrayList<>();

  /**
   * Construct the series.
   * @param coefficient map k and j to the coefficient of x^j in F_k
   */
  public LogarithmicPowerSum(final BiFunction<Integer, Integer, Z> coefficient) {
    mCoefficient = coefficient;
  }

  private final class Row {
    private final int mK;
    private final List<Integer> mIndices = new ArrayList<>();
    private final List<Z> mValues = new ArrayList<>();
    private final List<Z> mPower = new ArrayList<>();
    private final Z mFirst;

    private Row(final int k) {
      mK = k;
      mFirst = mCoefficient.apply(k, 1);
    }

    private Z nextCoefficient() {
      final int r = mPower.size();
      if (r == 0) {
        mPower.add(mFirst.pow(mK));
      } else {
        // With f = F_k/x and g = f^k, use f g' = k f' g.
        final Z value = mCoefficient.apply(mK, r + 1);
        if (!value.isZero()) {
          mIndices.add(r);
          mValues.add(value);
        }
        Z sum = Z.ZERO;
        for (int i = 0; i < mIndices.size(); ++i) {
          final int j = mIndices.get(i);
          sum = sum.add(mValues.get(i).multiply(mPower.get(r - j)).multiply((mK + 1L) * j - r));
        }
        mPower.add(sum.divide(mFirst.multiply(r)));
      }
      return mPower.get(r);
    }
  }

  @Override
  public Z next() {
    final int n = mRows.size() + 1;
    mRows.add(new Row(n));
    Z sum = Z.ZERO;
    for (final Row row : mRows) {
      // n/k times [x^n] F_k^k is integral by differentiation.
      sum = sum.add(row.nextCoefficient().multiply(n).divide(row.mK));
    }
    return sum;
  }
}
