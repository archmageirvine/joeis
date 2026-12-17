package irvine.oeis.a034;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.CachedSequence;

/**
 * A034791 a(n) is square mod a(i), i &lt; n.
 * @author Sean A. Irvine
 */
public class A034791 extends CachedSequence {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mProducts = new TreeSet<>();
  private Z mP = Z.TWO;
  private int mCount = 0;

  /** Construct the sequence. */
  public A034791() {
    super(1);
  }

  // As in Mathar's comment, earlier terms are squares modulo the candidate.
  private boolean accept(final Z candidate, final boolean prime) {
    for (int k = 2; k <= mCount; ++k) {
      final Z t = a(k);
      if (prime ? t.jacobi(candidate) != 1 : !ZUtils.isQuadraticResidue(t, candidate)) {
        return false;
      }
    }
    return true;
  }

  @Override
  protected Z compute(final Z n) {
    if (n.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    final int index = n.intValueExact();
    while (mCount + 1 < index) {
      a(mCount + 1);
    }
    if (index == 1) {
      ++mCount;
      return Z.ONE;
    }
    // Every proper divisor was accepted earlier, by reducing the congruences.
    // No p^2 divides a term, since p is not a square modulo p^2.
    while (true) {
      final boolean prime = mProducts.isEmpty() || mP.compareTo(mProducts.first()) < 0;
      final Z candidate = prime ? mP : mProducts.pollFirst();
      if (prime) {
        mP = mPrime.nextPrime(mP);
      }
      if (accept(candidate, prime)) {
        for (int k = 2; k <= mCount; ++k) {
          if (candidate.gcd(a(k)).equals(Z.ONE)) {
            mProducts.add(candidate.multiply(a(k)));
          }
        }
        ++mCount;
        return candidate;
      }
    }
  }
}
