package irvine.oeis.a328;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.group.UnitGroup;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328420 Numbers k such that A317993(k) sets a new record; numbers k such that (Z/mZ)* = (Z/kZ)* has more solutions for m than all k' &lt; k, where (Z/mZ)* is the multiplicative group of integers modulo m.
 * @author Gregory Morse
 */
public class A328420 extends Sequence1 {

  private static final class GroupType {
    private final int mFirst;
    private int mCount;

    private GroupType(final int first) {
      mFirst = first;
    }
  }

  private static final int BLOCK_SIZE = 1 << 16;
  private final BitSet mVisitedOrders = new BitSet();
  private final HashMap<Integer, Integer> mCandidates = new HashMap<>();
  private int mN = 0;
  private int mBest = 0;
  private int[] mPhi = {0};
  private int[] mCounts = {0};

  private int upperBound(final int limit) {
    final Fast prime = new Fast();
    long p = 1;
    long minTotient = 1;
    Z primorial = Z.ONE;
    while (true) {
      p = prime.nextPrime(p);
      if (minTotient > limit / (p - 1)) {
        return primorial.multiply(limit).divide(minTotient).intValueExact();
      }
      primorial = primorial.multiply(p);
      minTotient *= p - 1;
    }
  }

  private void sieve(final int limit) {
    // At most the primorial's number of distinct primes can occur in an inverse
    // totient. Their smallest possible primes give the worst ratio n / phi(n).
    final int upper = upperBound(limit);
    final int[] phi = new int[limit + 1];
    final int[] counts = new int[limit + 1];
    final Fast prime = new Fast();
    final List<Integer> primes = new ArrayList<>();
    for (long p = 2; p * p <= upper; p = prime.nextPrime(p)) {
      primes.add((int) p);
    }
    final int[] remaining = new int[BLOCK_SIZE];
    final int[] values = new int[BLOCK_SIZE];
    for (int low = 1; low <= upper; low += BLOCK_SIZE) {
      final int len = Math.min(BLOCK_SIZE, upper - low + 1);
      for (int k = 0; k < len; ++k) {
        remaining[k] = low + k;
        values[k] = low + k;
      }
      for (final int p : primes) {
        if ((long) p * p > (long) low + len - 1) {
          break;
        }
        for (int k = (p - low % p) % p; k < len; k += p) {
          values[k] -= values[k] / p;
          do {
            remaining[k] /= p;
          } while (remaining[k] % p == 0);
        }
      }
      for (int k = 0; k < len; ++k) {
        if (remaining[k] > 1) {
          values[k] -= values[k] / remaining[k];
        }
        if (values[k] <= limit) {
          ++counts[values[k]];
        }
        if (low + k <= limit) {
          phi[low + k] = values[k];
        }
      }
    }
    mPhi = phi;
    mCounts = counts;
  }

  private void classify(final int order) {
    // Enumerate each relevant inverse-totient set once. Only the smallest
    // modulus of a group type can set a new record for that type.
    final HashMap<List<Z>, GroupType> types = new HashMap<>();
    for (final Z n : InverseEuler.inversePhi(order)) {
      final List<Z> factors = UnitGroup.invariantFactors(n);
      ++types.computeIfAbsent(factors, k -> new GroupType(n.intValueExact())).mCount;
    }
    for (final GroupType type : types.values()) {
      if (type.mCount > mBest && type.mFirst >= mN) {
        mCandidates.put(type.mFirst, type.mCount);
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (++mN == mPhi.length) {
        sieve(Math.max(32, Math.multiplyExact(2, mPhi.length - 1)));
      }
      // Isomorphic groups have the same order, so only check a possible record.
      final int order = mPhi[mN];
      if (mCounts[order] > mBest && !mVisitedOrders.get(order)) {
        classify(order);
        mVisitedOrders.set(order);
      }
      final Integer count = mCandidates.remove(mN);
      if (count != null && count > mBest) {
        mBest = count;
        return Z.valueOf(mN);
      }
    }
  }
}
