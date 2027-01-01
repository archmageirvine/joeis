package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A141712 Triangle T, read by rows, where the n-th diagonal of T equals the BINOMIAL transform of the (n-1)-th diagonal of T^2 for n&gt;=1, with the zeroth diagonal set to all 1's and where T^2 denotes the matrix square of T.
 * @author Gregory Morse
 */
public class A141712 extends Triangle {

  /** Construct the sequence. */
  public A141712() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final int row = n - k + j - 1;
      Z square = Z.ZERO;
      for (int i = j; i <= row; ++i) {
        square = square.add(get(row, i).multiply(get(i, j)));
      }
      sum = sum.add(Functions.BINOMIAL.z(k, j).multiply(square));
    }
    return sum;
  }
}
