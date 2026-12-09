package irvine.oeis.a374;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a347.A347381;

/**
 * A374219 Composite numbers k such that A347381 obtains the same value for all divisors of k that are larger than one, where A347381 is the distance from n to the nearest common ancestor of n and sigma(n) in the Doudna-tree (A005940).
 * where A347381 is the distance from n to the nearest common ancestor of n and sigma(n) in the Doudna-tree (A005940).
 * @author Gregory Morse
 */
public class A374219 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final A347381 mDistance = new A347381();
  private long mLimit = 1;
  private Iterator<Long> mTerms = Collections.emptyIterator();

  private void products(final TreeSet<Long> out, final List<Long> primes, final int distance, final long low,
                        final long product, final int start) {
    for (int j = start; j < primes.size(); ++j) {
      final long p = primes.get(j);
      if (p > mLimit / product) {
        break;
      }
      final long child = p * product;
      if (product != 1) {
        final Z label = Z.valueOf(child);
        // A failing divisor cannot be removed by multiplying by more primes.
        if (mDistance.a(label).intValueExact() != distance) {
          continue;
        }
        // A divisor may skip a factor along the generation path.
        boolean valid = true;
        for (final Z d : Jaguar.factor(label).divisors()) {
          if (!d.isOne() && !d.equals(label) && mDistance.a(d).intValueExact() != distance) {
            valid = false;
            break;
          }
        }
        if (!valid) {
          continue;
        }
        if (child > low) {
          out.add(child);
        }
      }
      products(out, primes, distance, low, child, j);
    }
  }

  private void advance() {
    final long low = mLimit;
    mLimit = Math.multiplyExact(2, mLimit);
    final long root = Functions.SQRT.l(mLimit);
    final Map<Integer, List<Long>> buckets = new HashMap<>();
    long rank = 1;
    long halfRank = 0;
    long nextHalfPrime = 2;
    int maxDistance = 0;
    // No even composite qualifies. A347381(2)=0 and A347381(4)=1.
    // An odd prime has positive distance, since the first even
    // descendant can be no smaller than twice the prime.
    for (long p = 3; p <= mLimit / 3; p = mPrime.nextPrime(p)) {
      ++rank;
      while (nextHalfPrime <= (p + 1) / 2) {
        ++halfRank;
        nextHalfPrime = mPrime.nextPrime(nextHalfPrime);
      }
      if (p <= root) {
        final int distance = mDistance.a(p).intValueExact();
        buckets.computeIfAbsent(distance, key -> new ArrayList<>()).add(p);
        maxDistance = Math.max(maxDistance, distance);
      } else if (rank - halfRank <= maxDistance) {
        // A composite has a prime divisor at most sqrt(limit).
        // The common prefix of p and p+1 has length at most
        // pi((p+1)/2), since p+1 is even and p has rank 10...0.
        final List<Long> bucket = buckets.get(mDistance.a(p).intValueExact());
        if (bucket != null) {
          bucket.add(p);
        }
      }
    }
    final TreeSet<Long> out = new TreeSet<>();
    for (final Map.Entry<Integer, List<Long>> bucket : buckets.entrySet()) {
      products(out, bucket.getValue(), bucket.getKey(), low, 1, 0);
    }
    mTerms = out.iterator();
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      advance();
    }
    return Z.valueOf(mTerms.next());
  }
}
