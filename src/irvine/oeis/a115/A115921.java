package irvine.oeis.a115;

import java.util.Arrays;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;

/**
 * A115921 Numbers k such that the decimal digits of phi(k) are a permutation of those of k.
 * @author Gregory Morse
 */
public class A115921 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK_SIZE);
  private long mStart = 1 - BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mPhi.sieve(mStart, 1);
        mIndex = 0;
      }
      final long n = mStart + mIndex;
      final long phi = mPhi.value(mIndex++);
      if ((n - phi) % 9 == 0 && Arrays.equals(ZUtils.digitCounts(n), ZUtils.digitCounts(phi))) {
        return Z.valueOf(n);
      }
    }
  }
}
