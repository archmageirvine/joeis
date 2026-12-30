package irvine.oeis.a062;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062575 a(n) = maximum over m of the size of the largest subset of pairwise relatively prime numbers in {m+1, m+2, ..., m+n}.
 * @author Gregory Morse
 */
public class A062575 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;
  private int mBest = 0;

  // A shift can put the multiples of p in any one residue class.
  // CRT makes these choices independent. That class may retain at
  // most one point. Primes with 2p > target impose no restriction
  // on a target-sized subset, by the pigeonhole principle.
  private boolean search(final Z points, final int p) {
    if (2 * p > mBest + 1) {
      return true;
    }
    final int next = (int) mPrime.nextPrime(p);
    final Z[] classes = new Z[p];
    for (int i = 0; i < p; ++i) {
      Z mask = Z.ZERO;
      for (int j = i; j < mN; j += p) {
        if (points.testBit(j)) {
          mask = mask.setBit(j);
        }
      }
      if (mask.bitCount() <= 1) {
        return search(points, next);
      }
      classes[i] = mask;
    }
    for (final Z mask : classes) {
      final Z rest = points.andNot(mask);
      if (rest.bitCount() >= mBest) {
        // An improvement over the previous interval must use both endpoints.
        final Z ends = mask.and(Z.ONE.setBit(mN - 1));
        if (ends.bitCount() < 2) {
          Z choices = ends.isZero() ? mask : ends;
          while (!choices.isZero()) {
            final int i = choices.getLowestSetBit();
            if (search(rest.setBit(i), next)) {
              return true;
            }
            choices = choices.clearBit(i);
          }
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (search(Z.ONE.shiftLeft(++mN).subtract(1), 2)) {
      ++mBest;
    }
    return Z.valueOf(mBest);
  }
}
