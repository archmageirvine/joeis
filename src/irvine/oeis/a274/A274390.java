package irvine.oeis.a274;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A274390 Array read by ascending antidiagonals: the coefficients in the iterations of Euler's tree function (A000169).
 * @author Gregory Morse
 */
public class A274390 extends Sequence0 {

  private final List<Z[]> mDiagonals = new ArrayList<>();
  private final List<Z[]> mWeights = new ArrayList<>();
  private int mN;
  private int mK;

  protected Z initial(final int k) {
    return k == 1 ? Z.ONE : Z.ZERO;
  }

  protected int degree(final int k) {
    return k + 1;
  }

  private Z[] weights(final int h) {
    while (mWeights.size() < h) {
      final int k = mWeights.size() + 1;
      final Z[] row = new Z[k];
      row[0] = Z.ONE;
      for (int i = 1; i < k; ++i) {
        row[i] = row[i - 1].multiply(k - i).multiply(k).divide(i);
      }
      mWeights.add(row);
    }
    return mWeights.get(h - 1);
  }

  // Substitution of the tree function: k! [x^k] T(x)^m / m! = C(k-1,m-1) k^(k-m).
  Z coefficient(final int n, final int k) {
    while (mDiagonals.size() <= n + k) {
      final int d = mDiagonals.size();
      final Z[] row = new Z[d + 1];
      for (int j = 0; j <= d; ++j) {
        final int h = degree(j);
        if (j == d || h == 0) {
          row[j] = initial(h);
        } else {
          final Z[] weights = weights(h);
          Z sum = Z.ZERO;
          for (int i = 0; i < h; ++i) {
            sum = sum.add(weights[i].multiply(mDiagonals.get(d - 1 - i)[j - i]));
          }
          row[j] = sum;
        }
      }
      mDiagonals.add(row);
    }
    return mDiagonals.get(n + k)[k];
  }

  @Override
  public Z next() {
    if (mK > mN) {
      ++mN;
      mK = 0;
    }
    return coefficient(mN - mK, mK++);
  }
}
