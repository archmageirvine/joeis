package irvine.oeis.a115;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115949 a(1)=1 and a(n)=least positive integer not yet in sequence, if n is even and a(n) = sum of least two positive integers not yet in sequence, if n is odd.
 * @author Gregory Morse
 */
public class A115949 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;
  private int mN = 0;

  @Override
  public Z next() {
    final int k = ++mN == 1 || (mN & 1) == 0 ? mLeast : Math.addExact(mLeast, mUsed.nextClearBit(mLeast + 1));
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    return Z.valueOf(k);
  }
}
