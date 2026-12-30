package irvine.oeis.a062;

import java.util.Arrays;
import java.util.Comparator;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062571 a(n) = minimum over nonnegative integers m of the size of the largest subset of pairwise relatively prime numbers in {m+1, m+2, ..., m+n}.
 * @author Gregory Morse
 */
public class A062571 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;
  private int mBest = 0;

  private boolean clique(final Z[] adj, final Z candidates, final int need) {
    Z remaining = candidates;
    while (remaining.bitCount() >= need) {
      final int i = remaining.getLowestSetBit();
      remaining = remaining.clearBit(i);
      if (need == 1 || clique(adj, remaining.and(adj[i]), need - 1)) {
        return true;
      }
    }
    return false;
  }

  // For each prime p < n the multiples of p occupy one residue class.
  // CRT realizes every combination. A coprime subset takes at most one
  // position from each selected class, and these are all the constraints.
  private boolean guaranteed(final Z[] allowed, final Z uncovered, final int used, final int p) {
    if (used + uncovered.bitCount() <= mBest) {
      return false;
    }
    // A clique avoiding even the potential conflicts from unassigned
    // primes works for every completion of this partial shift.
    final Z[] safe = allowed.clone();
    for (int q = p; q < mN; q = (int) mPrime.nextPrime(q)) {
      for (int i = 0; i < mN - q; ++i) {
        for (int j = i + q; j < mN; j += q) {
          safe[i] = safe[i].clearBit(j);
        }
      }
    }
    if (clique(safe, Z.ONE.shiftLeft(mN).subtract(1), mBest + 1)) {
      return true;
    }
    if (p >= mN) {
      return false;
    }
    final Z[] masks = new Z[p];
    for (int i = 0; i < p; ++i) {
      Z mask = Z.ZERO;
      for (int j = i; j < mN; j += p) {
        mask = mask.setBit(j);
      }
      masks[i] = mask;
    }
    Arrays.sort(masks, Comparator.comparingInt(mask -> -uncovered.and(mask).bitCount()));
    for (final Z mask : masks) {
      final Z[] next = allowed.clone();
      for (Z bits = mask; !bits.isZero(); bits = bits.clearBit(bits.getLowestSetBit())) {
        final int i = bits.getLowestSetBit();
        next[i] = next[i].andNot(mask);
      }
      if (!guaranteed(next, uncovered.andNot(mask), used + 1, (int) mPrime.nextPrime(p))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    // Extending an interval can increase the minimum by at most one.
    final Z[] allowed = new Z[++mN];
    final Z all = Z.ONE.shiftLeft(mN).subtract(1);
    Arrays.fill(allowed, all);
    if (guaranteed(allowed, all, 0, 2)) {
      ++mBest;
    }
    return Z.valueOf(mBest);
  }
}
