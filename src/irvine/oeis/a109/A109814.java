package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows;
import irvine.oeis.Sequence1;

/**
 * A109814 a(n) is the largest k such that n can be written as sum of k consecutive positive integers.
 * @author Gregory Morse
 */
public class A109814 extends Sequence1 {

  private long mN = 0;
  private long mLargest = 0;

  @Override
  public Z next() {
    ++mN;
    if ((mLargest + 1) * (mLargest + 2) / 2 <= mN) {
      ++mLargest;
    }
    long k = mLargest;
    while (ProgressionPartitionRows.first(mN, k, 1) == 0) {
      --k;
    }
    return Z.valueOf(k);
  }
}
