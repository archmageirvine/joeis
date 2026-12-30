package irvine.oeis.a277;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277710 Square array A(r,c), where each row r lists all numbers k for which A264977(k) = r, read by downwards antidiagonals: A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A277710 extends Sequence1 {

  private final List<Long> mLast = new ArrayList<>();
  private int mRow = 0;

  // Evaluate A264977(k) and its neighbor by reading the bits from the left.
  static long value(final long k) {
    long a = 0;
    long b = 1;
    for (long bit = Long.highestOneBit(k); bit != 0; bit >>>= 1) {
      if ((k & bit) == 0) {
        b ^= a;
        a *= 2;
      } else {
        a ^= b;
        b *= 2;
      }
    }
    return a;
  }

  @Override
  public Z next() {
    if (mRow == mLast.size()) {
      mLast.add(0L);
      mRow = 0;
    }
    long k = mLast.get(mRow);
    while (value(++k) != mRow + 1) {
      // Search this row from the previous occurrence.
    }
    mLast.set(mRow++, k);
    return Z.valueOf(k);
  }
}
