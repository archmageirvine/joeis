package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A238872 Number of strongly unimodal compositions of n with absolute difference of successive parts = 1.
 * @author Gregory Morse
 */
public class A238872 extends Sequence0 {

  private long[] mTerms = {1};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      final int size = 2 * mTerms.length;
      mTerms = new long[size];
      mTerms[0] = 1;
      for (int peak = 1; peak < size; ++peak) {
        int left = peak;
        for (int first = peak; first > 0 && left < size; --first) {
          int total = left;
          for (int last = peak; last >= first && total < size; --last) {
            mTerms[total] += last == first ? 1 : 2;
            total += last - 1;
          }
          left += first - 1;
        }
      }
    }
    return Z.valueOf(mTerms[mN]);
  }
}
