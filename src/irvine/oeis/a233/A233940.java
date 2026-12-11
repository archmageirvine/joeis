package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BinaryWordOverlapCounts;

/**
 * A233940 Number T(n,k) of binary words of length n with exactly k (possibly overlapping) occurrences of the subword given by the binary expansion of n; triangle T(n,k), n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A233940 extends Sequence0 {

  /** Construct the sequence. */
  public A233940() {
    super();
  }

  private final BinaryWordOverlapCounts mCounts = new BinaryWordOverlapCounts(-1);
  private Z[] mRow = {};
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    while (true) {
      if (mK == mRow.length) {
        mRow = mCounts.row(++mN, mN);
        mK = 0;
      }
      final Z count = mRow[mK++];
      if (!count.isZero()) {
        return count;
      }
    }
  }
}
