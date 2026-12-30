package irvine.oeis.a390;

import java.util.Collections;
import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A390314 a(1) = 1; for n &gt; 1, a(n) is the smallest unused number such that the sum a(1) + ... + a(n) is coprime to the product a(1) * ... * a(n).
 * @author Gregory Morse
 */
public class A390314 extends Sequence1 {

  private final HashSet<Long> mUsed = new HashSet<>();
  private Z mSum = Z.ZERO;
  private final HashSet<Z> mPrimes = new HashSet<>();
  private long mLeast = 2;

  private boolean isCoprimeToProduct(final Z sum) {
    for (final Z p : Jaguar.factor(sum).toZArray()) {
      if (mPrimes.contains(p)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    if (mSum.isZero()) {
      mSum = Z.ONE;
      return Z.ONE;
    }
    // Once 2 is chosen the sum must remain odd.
    while (mUsed.remove(mLeast)) {
      mLeast += 2;
    }
    for (long k = mLeast; ; k += 2) {
      if (!mUsed.contains(k) && mSum.gcd(k).isOne() && isCoprimeToProduct(mSum.add(k))) {
        mUsed.add(k);
        mSum = mSum.add(k);
        Collections.addAll(mPrimes, Jaguar.factor(k).toZArray());
        return Z.valueOf(k);
      }
    }
  }
}
