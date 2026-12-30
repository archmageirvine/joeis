package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A217438 Triangle with the chains described in A217287.
 * @author Gregory Morse
 */
public class A217438 extends Sequence1 {

  private final A217287 mLengths = new A217287();
  private long mRow;
  private long mNext;
  private long mEnd;

  @Override
  public Z next() {
    if (mNext == mEnd) {
      mNext = ++mRow;
      mEnd = mNext + mLengths.next().longValueExact();
    }
    return Z.valueOf(mNext++);
  }
}
