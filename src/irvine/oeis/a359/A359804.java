package irvine.oeis.a359;

import java.util.HashMap;
import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359804 a(1) = 1, a(2) = 2; thereafter let p be the smallest prime that does not divide a(n-2)*a(n-1), then a(n) is the smallest multiple of p that is not yet in the sequence.
 * @author Gregory Morse
 */
public class A359804 extends Sequence1 {

  private final HashMap<Z, Z> mCursor = new HashMap<>();
  private final HashSet<Z> mUsed = new HashSet<>();
  private Z mOlder = Z.ZERO;
  private Z mPrevious = Z.ZERO;
  private Z mPrime = Z.TWO;

  /**
   * Return the prime selected to generate the most recent term.
   * @return selected prime (2 for the initial terms)
   */
  public Z selectedPrime() {
    return mPrime;
  }

  @Override
  public Z next() {
    final Z term;
    if (mOlder.isZero()) {
      term = mPrevious.add(1);
      mUsed.add(term);
    } else {
      Z p = Z.TWO;
      while (mOlder.mod(p).isZero() || mPrevious.mod(p).isZero()) {
        p = Functions.NEXT_PRIME.z(p);
      }
      Z k = mCursor.getOrDefault(p, Z.ZERO);
      do {
        k = k.add(p);
      } while (!mUsed.add(k));
      mCursor.put(p, k);
      mPrime = p;
      term = k;
    }
    mOlder = mPrevious;
    mPrevious = term;
    return term;
  }
}
