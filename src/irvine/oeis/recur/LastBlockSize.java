package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Size of the block with greatest least element in a set partition.
 * @author Gregory Morse
 */
public final class LastBlockSize {

  private final List<Z> mSigned = new ArrayList<>(List.of(Z.ONE));

  private Z signedBell(final int n) {
    while (mSigned.size() <= n) {
      final int k = mSigned.size() - 1;
      Z total = Z.ZERO;
      Z choose = Z.ONE;
      for (int j = 0; j <= k; ++j) {
        total = total.subtract(choose.multiply(mSigned.get(j)));
        choose = choose.multiply(k - j).divide(j + 1L);
      }
      mSigned.add(total);
    }
    return mSigned.get(n);
  }

  /**
   * Count partitions having a last block of a given size.
   * @param n number of elements
   * @param k size of the last block
   * @return count
   */
  public Z count(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // The EGF f for last block size k satisfies f' = e^x f + x^(k-1)/(k-1)!.
    // Apply the integrating factor exp(1-e^x) and read the coefficient.
    Z total = Z.ZERO;
    Z choose = Binomial.binomial(n, k);
    Z weight = Z.ONE;
    for (int j = 0; j <= n - k; ++j) {
      total = total.add(choose.multiply(weight).multiply(Functions.BELL.z(n - k - j)).multiply(signedBell(j)));
      choose = choose.multiply(n - k - j).divide(k + j + 1L);
      weight = weight.multiply(k + j).divide(j + 1L);
    }
    return total;
  }
}
