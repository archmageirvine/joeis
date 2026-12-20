package irvine.oeis.a230;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A230028 Numbers n such that phi(n) = reversal(n-20).
 * @author Georg Fischer
 */
public class A230028 extends Sequence1 {

  private static final int BLOCK = 100000;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK);
  private long mStart = 20;
  private int mIndex = BLOCK;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK) {
        // phi(n) is even. Skip blocks where n - 20 starts with an odd digit.
        while (mStart > BLOCK && (Functions.REVERSE.l(mStart - 20) & 1) != 0) {
          mStart = Math.addExact(mStart, BLOCK);
        }
        mPhi.sieve(mStart, 1);
        mIndex = 0;
      }
      final int k = mIndex++;
      final long n = mStart + k;
      if (mIndex == BLOCK) {
        mStart = Math.addExact(mStart, BLOCK);
      }
      if (n > 20 && mPhi.value(k) == Functions.REVERSE.l(n - 20)) {
        return Z.valueOf(n);
      }
    }
  }
}
