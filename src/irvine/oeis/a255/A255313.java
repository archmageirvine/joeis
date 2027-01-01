package irvine.oeis.a255;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A255313 Triangle read by rows: row n contains the sums of adjacent pairs of terms in row n of A088643.
 * @author Gregory Morse
 */
public class A255313 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final BitSet mPrimes = new BitSet();
  private final BitSet mUnused = new BitSet();
  private long mP = 2;
  private int mN = 1;
  private int mLast;

  private void startRow() {
    mLast = ++mN;
    mUnused.clear();
    mUnused.set(1, mN);
    while (mP < 2L * mN) {
      mPrimes.set((int) mP);
      mP = mPrime.nextPrime(mP);
    }
  }

  private int nextSum() {
    for (int k = mUnused.previousSetBit(mN - 1); k > 0; k = mUnused.previousSetBit(k - 1)) {
      final int sum = mLast + k;
      if (mPrimes.get(sum)) {
        mUnused.clear(k);
        mLast = k;
        return sum;
      }
    }
    return 0;
  }

  protected BitSet distinctSums() {
    startRow();
    final BitSet sums = new BitSet();
    for (int v = nextSum(); v != 0; v = nextSum()) {
      sums.set(v);
    }
    return sums;
  }

  @Override
  public Z next() {
    int v;
    while ((v = nextSum()) == 0) {
      startRow();
    }
    return Z.valueOf(v);
  }
}
