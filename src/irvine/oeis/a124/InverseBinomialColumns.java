package irvine.oeis.a124;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.DirectArray;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * Inverse binomial transform of each column of a rectangular array.
 * @author Gregory Morse
 */
class InverseBinomialColumns extends LambdaTriangle {

  InverseBinomialColumns(final DirectArray array, final int firstRow) {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        final Z term = Binomial.binomial(k, j).multiply(array.a(j + firstRow, n));
        sum = ((k - j) & 1) == 0 ? sum.add(term) : sum.subtract(term);
      }
      return sum;
    });
  }
}
