package irvine.oeis.a266;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004074;

/**
 * A266411 a(1) = 1, after which each a(n) = (A004074(n)+1)-th number selected from those not yet in the sequence.
 * @author Gregory Morse
 */
public class A266411 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private final A004074 mRank = new A004074();
  private int mN = 0;
  private int mFirst = 1;

  protected int rank(final int n) {
    return n == 1 ? 1 : mRank.a(n).intValueExact() + 1;
  }

  @Override
  public Z next() {
    int t = mFirst;
    for (int k = rank(++mN); k > 1; --k) {
      t = mUsed.nextClearBit(t + 1);
    }
    mUsed.set(t);
    if (t == mFirst) {
      mFirst = mUsed.nextClearBit(t + 1);
    }
    return Z.valueOf(t);
  }
}
