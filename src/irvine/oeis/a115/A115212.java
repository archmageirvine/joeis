package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.RecordSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A115212 Record values in A113504.
 * @author Gregory Morse
 */
public class A115212 extends RecordSequence {

  /** Construct the sequence. */
  public A115212() {
    super(1, binaryCounts(), false);
  }

  static Sequence binaryCounts() {
    return new Sequence0() {
      private final long[] mCounts = new long[Long.SIZE];
      private long mN = -1;

      @Override
      public Z next() {
        // A113504 only needs the histogram of binary digit totals.
        final long value = ++mN == 0 ? 1 : mCounts[Long.bitCount(mN)];
        ++mCounts[Long.bitCount(value)];
        return Z.valueOf(value);
      }
    };
  }
}
