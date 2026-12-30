package irvine.oeis.a357;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A357644 Number of integer compositions of n into parts that are alternately unequal and equal.
 * @author Gregory Morse
 */
public class A357644 extends Sequence0 {

  // A singleton followed by pairs of equal parts, and an optional
  // final singleton. Consecutive blocks must have different values.
  private final List<Z[]> mEnds = new ArrayList<>();
  private final List<Z> mTotals = new ArrayList<>();

  private Z extend(final int n, final int d) {
    final Z[] row = mEnds.get(n);
    return mTotals.get(n).subtract(n == d ? Z.ONE : d < row.length ? row[d] : Z.ZERO);
  }

  @Override
  public Z next() {
    final int n = mEnds.size();
    final Z[] row = new Z[(n + 1) / 2];
    Z sum = n == 0 ? Z.ZERO : Z.ONE;
    for (int d = 1; d < row.length; ++d) {
      row[d] = extend(n - 2 * d, d);
      sum = sum.add(row[d]);
    }
    mEnds.add(row);
    mTotals.add(sum);
    for (int d = 1; d < n; ++d) {
      sum = sum.add(extend(n - d, d));
    }
    return n == 0 ? Z.ONE : sum;
  }
}
