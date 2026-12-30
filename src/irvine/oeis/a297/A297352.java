package irvine.oeis.a297;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A297352 a(n) is the smallest positive number not yet in the sequence that if n is even, contains the smallest digit in a(n-1), and if n is odd, contains the largest digit in a(n-1); a(1)=0.
 * @author Gregory Morse
 */
public class A297352 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private final int[] mFirst = new int[10];
  private boolean mMin;
  private int mLast = -1;

  protected A297352(final boolean min) {
    mMin = min;
  }

  /** Construct the sequence. */
  public A297352() {
    this(true);
  }

  @Override
  public Z next() {
    if (mLast == -1) {
      mLast = 0;
      return Z.ZERO;
    }
    final int d = (mMin ? Functions.DIGIT_MIN : Functions.DIGIT_MAX).i(mLast);
    mMin = !mMin;
    int k = mUsed.nextClearBit(mFirst[d] + 1);
    while (Integer.toString(k).indexOf('0' + d) < 0) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mFirst[d] = k;
    mLast = k;
    return Z.valueOf(k);
  }
}
