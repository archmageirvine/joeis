package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a130.A130517;

/**
 * A220053 Partial sums in rows of A130517, triangle read by rows.
 * @author Gregory Morse
 */
public class A220053 extends Sequence1 {

  private final A130517 mSeq = new A130517();
  private long mRow = 0;
  private long mRemaining = 0;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mSum = Z.ZERO;
      mRemaining = ++mRow;
    }
    --mRemaining;
    mSum = mSum.add(mSeq.next());
    return mSum;
  }
}
