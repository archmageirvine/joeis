package irvine.oeis.a102;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.PartDivisorPartitions;
import irvine.oeis.Sequence1;

/**
 * A102627 Number of partitions of n into distinct parts in which the number of parts divides n.
 * @author Gregory Morse
 */
public class A102627 extends Sequence1 {
  private int mN = 0;
  private Z[] mTerms = new Z[0];

  private void extend() {
    final int size = Math.max(16, Math.multiplyExact(2, mTerms.length));
    final Z[] row = new Z[size];
    Arrays.fill(row, Z.ZERO);
    row[0] = Z.ONE;
    mTerms = new Z[size];
    Arrays.fill(mTerms, Z.ZERO);
    for (int k = 1, start = 1; start < size; ++k, start += k) {
      PartDivisorPartitions.addUnrestricted(row, k);
      // Subtract the staircase 1,2,...,k, leaving at most k parts.
      for (int n = start + (k - start % k) % k; n < size; n += k) {
        mTerms[n] = mTerms[n].add(row[n - start]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      extend();
    }
    return mTerms[mN];
  }
}
