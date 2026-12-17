package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Diagonal coefficients of shifted products of equal powers of partition factors.
 * @author Gregory Morse
 */
public class ShiftedPartitionProduct extends Sequence0 {

  private final int mShift;
  private final int mPower;
  private final List<Z> mTerms = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param shift remove this multiple of the part size from each factor's degree
   * @param power positive for powers of 1+x^k, negative for powers of 1-x^k
   */
  public ShiftedPartitionProduct(final int shift, final int power) {
    mShift = shift;
    mPower = power;
    mTerms.add(Z.ONE);
  }

  private int degree(final int n) {
    return Math.toIntExact(n + (long) mShift * n * (n + 1L) / 2);
  }

  // Reuse each partial product up to the precision required for the whole block.
  private void extend(final int limit) {
    final Z[] c = new Z[degree(limit) + 1];
    Arrays.fill(c, Z.ZERO);
    c[0] = Z.ONE;
    int high = 0;
    for (int k = 1; k <= limit; ++k) {
      for (int j = 0; j < Math.abs(mPower); ++j) {
        if (mPower > 0) {
          high = Math.min(c.length - 1, high + k);
          for (int i = high; i >= k; --i) {
            c[i] = c[i].add(c[i - k]);
          }
        } else {
          for (int i = k; i < c.length; ++i) {
            c[i] = c[i].add(c[i - k]);
          }
        }
      }
      if (k == mTerms.size()) {
        mTerms.add(c[degree(k)]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mTerms.size()) {
      extend(mN + mN / 4);
    }
    return mTerms.get(mN);
  }
}
