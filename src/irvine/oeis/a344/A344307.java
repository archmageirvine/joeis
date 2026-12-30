package irvine.oeis.a344;

import java.util.BitSet;
import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A344307 a(n) is the smallest number not yet in the sequence that satisfies the following condition: if p is a prime factor of a(n), the next p terms are coprime to p.
 * @author Gregory Morse
 */
public class A344307 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private final HashMap<Integer, Long> mBlocked = new HashMap<>();
  private final HashMap<Integer, Long> mRetry = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    for (int k = mUsed.nextClearBit(1); ; k = mUsed.nextClearBit(k + 1)) {
      if (mRetry.getOrDefault(k, 0L) <= mN) {
        final Z[] primes = Jaguar.factor(k).toZArray();
        long retry = 0;
        for (final Z p : primes) {
          retry = Math.max(retry, mBlocked.getOrDefault(p.intValue(), 0L));
        }
        if (retry <= mN) {
          for (final Z p : primes) {
            mBlocked.put(p.intValue(), mN + p.intValue() + 1);
          }
          mUsed.set(k);
          mRetry.remove(k);
          return Z.valueOf(k);
        }
        mRetry.put(k, retry);
      }
    }
  }
}
