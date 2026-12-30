package irvine.oeis.a353;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A353888 a(n) is the least positive integer not occurring earlier in the sequence that contains at least one digit not in a(n-1); a(1)=1.
 * @author Gregory Morse
 */
public class A353888 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;
  private int mMask = 0;

  @Override
  public Z next() {
    if (mMask == 1023) {
      return null;
    }
    int k = mLeast;
    while ((Functions.SYNDROME.i(k) & ~mMask) == 0) {
      k = mUsed.nextClearBit(k + 1);
    }
    mMask = Functions.SYNDROME.i(k);
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    return Z.valueOf(k);
  }
}
