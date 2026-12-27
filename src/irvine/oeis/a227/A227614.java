package irvine.oeis.a227;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A227614 Number of partitions of n into distinct parts with perimeter n-2.
 * @author Gregory Morse
 */
public class A227614 extends AbstractSequence {

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  /** Construct the sequence. */
  public A227614() {
    super(6);
  }

  @Override
  public Z next() {
    // Parts 1, 2, 3 are mandatory, 4 forbidden. No further run of three is allowed.
    if (++mN == mCounts.length) {
      final int size = 2 * mN + 16;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      mCounts[0] = Z.ONE;
      Z[] prev = mCounts.clone();
      Z[] older = mCounts.clone();
      for (int k = 5; k < size; ++k) {
        final Z[] next = mCounts.clone();
        for (int j = k; j < size; ++j) {
          next[j] = next[j].add(prev[j - k]);
          if (k > 5 && j >= 2 * k - 1) {
            next[j] = next[j].add(older[j - 2 * k + 1]);
          }
        }
        older = prev;
        prev = mCounts;
        mCounts = next;
      }
    }
    return mCounts[mN];
  }
}
