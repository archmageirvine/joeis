package irvine.oeis.a401;

import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401975 Numbers whose prime indices have a unique 1-based restricted growth permutation.
 * @author Gregory Morse
 */
public class A401975 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeMap<Z, Long> mNext = new TreeMap<>();
  private long mP = 1;
  private Z mPrimorial = Z.ONE;

  @Override
  public Z next() {
    // Only the largest prime index can repeat. Merge the geometric progressions.
    if (mNext.isEmpty() || mPrimorial.compareTo(mNext.firstKey()) < 0) {
      final Z result = mPrimorial;
      if (mP > 1) {
        mNext.put(result.multiply(mP), mP);
      }
      mP = mPrime.nextPrime(mP);
      mPrimorial = result.multiply(mP);
      return result;
    }
    final Z result = mNext.firstKey();
    final long p = mNext.remove(result);
    mNext.put(result.multiply(p), p);
    return result;
  }
}
