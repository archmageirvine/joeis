package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A366064 Record values of A366091.
 * @author Gregory Morse
 */
public class A366064 extends Sequence1 {
  private int[] mCounts = new int[0];
  private int mN = -1;
  private int mRecord = 0;

  private void expand() {
    final int oldLength = mCounts.length;
    final int size = Math.max(32, Math.multiplyExact(oldLength, 2));
    final int end = size - 1;
    mCounts = new int[size];
    for (int c = 0; c <= Functions.SQRT.i(end / 3); ++c) {
      final int c2 = 3 * c * c;
      for (int b = 0; b <= Functions.SQRT.i((end - c2) / 2); ++b) {
        final int offset = c2 + 2 * b * b;
        // Earlier positions have already been scanned for records.
        final int first = oldLength <= offset ? 0 : 1 + Functions.SQRT.i(oldLength - offset - 1);
        final int last = Functions.SQRT.i(end - offset);
        for (int a = first; a <= last; ++a) {
          ++mCounts[offset + a * a];
        }
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (++mN >= mCounts.length) {
        expand();
      }
      if (mCounts[mN] > mRecord) {
        mRecord = mCounts[mN];
        return Z.valueOf(mRecord);
      }
    }
  }
}
