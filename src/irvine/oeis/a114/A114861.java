package irvine.oeis.a114;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A114861 a(n) is smallest positive integer not among the earlier terms of the sequence, not equal to n and which is coprime to its adjacent terms in the sequence.
 * @author Gregory Morse
 */
public class A114861 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;
  private int mLast = 1;
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    int k = mLeast;
    while (k == mN || Functions.GCD.i(mLast, k) != 1) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLast = k;
    mLeast = mUsed.nextClearBit(mLeast);
    return Z.valueOf(k);
  }
}
