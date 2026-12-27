package irvine.oeis.a391;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A391611 The number of partitions of n into parts so that there exists exactly one part whose multiplicity is equal to its value.
 * @author Gregory Morse
 */
public class A391611 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = {Z.ZERO};

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] none = new Z[size];
      for (int i = 0; i < size; ++i) {
        none[i] = Functions.PARTITIONS.z(i);
      }
      // Multiplicity k of part k contributes a fraction x^(k^2) (1 - x^k)
      // of the unrestricted factor. Track zero and one such matches.
      for (int k = 1; k <= (size - 1) / k; ++k) {
        for (int i = size - 1; i >= k * k; --i) {
          final int j = i - k * k;
          final Z first = j < k ? none[j] : none[j].subtract(none[j - k]);
          final Z second = j < k ? mCounts[j] : mCounts[j].subtract(mCounts[j - k]);
          mCounts[i] = mCounts[i].add(first).subtract(second);
          none[i] = none[i].subtract(first);
        }
      }
    }
    return mCounts[mN];
  }
}
