package irvine.oeis.a102;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A102568 a(n+1) = if a(n-1)=a(n)-1 then 2*a(n) else smallest number not occurring earlier; a(1)=1, a(2)=2.
 * @author Gregory Morse
 */
public class A102568 extends Sequence1 {

  private final Set<Z> mAhead = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mPrevious = Z.ZERO;
  private boolean mConsecutive = false;

  @Override
  public Z next() {
    final Z next;
    if (mConsecutive) {
      next = mPrevious.multiply2();
      mAhead.add(next);
    } else {
      next = mLeast;
      do {
        mLeast = mLeast.add(1);
      } while (mAhead.remove(mLeast));
    }
    mConsecutive = !mPrevious.isZero() && next.equals(mPrevious.add(1));
    mPrevious = next;
    return next;
  }
}
