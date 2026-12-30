package irvine.oeis.a367;

import java.util.ArrayDeque;
import java.util.Collections;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A367292 An inventory sequence: the first row contains the value 1, subsequent rows contains the number of terms in prior rows whose binary expansions contain 2^0 (provided this number is nonzero), then the number of terms for 2^1 (provided it is &gt; 0), then for 2^2, etc.
 * @author Gregory Morse
 */
public class A367292 extends Sequence1 {

  private final DynamicLongArray mCounts = new DynamicLongArray();
  private final ArrayDeque<Long> mRow = new ArrayDeque<>(Collections.singleton(1L));

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      for (int k = 0; k < mCounts.length(); ++k) {
        if (mCounts.get(k) != 0) {
          mRow.add(mCounts.get(k));
        }
      }
    }
    final long t = mRow.remove();
    for (long x = t; x != 0; x &= x - 1) {
      mCounts.increment(Long.numberOfTrailingZeros(x));
    }
    return Z.valueOf(t);
  }
}
