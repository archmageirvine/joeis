package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;
import irvine.oeis.PrependSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A368570 Numbers k such that both k and k+1 are the sums of consecutive squares.
 * @author Gregory Morse
 */
public class A368570 extends Sequence1 {

  private final Sequence mSums = new PrependSequence(new ConsecutiveWindowSums(n -> Z.valueOf(n).square(), 1, 1, 1), 0);
  private Z mLast = Z.valueOf(-2);
  private int mRun = 0;

  @Override
  public Z next() {
    do {
      final Z t = mSums.next();
      mRun = t.equals(mLast.add(1)) ? mRun + 1 : 1;
      mLast = t;
    } while (mRun < 2);
    return mLast.subtract(1);
  }
}
