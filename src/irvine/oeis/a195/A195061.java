package irvine.oeis.a195;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A195061 a(n) is the minimum numbers of ks in the sum of a=b_k+c_k, b_k is positive even number and c_k is odd number greater than or equal to -1, and b and c has only prime factors smaller than sqrt(prime(n)), such that the prime factors of all b_k and c_k contain every primes that is smaller than the square root of n-th prime.
 * @author Gregory Morse
 */
public class A195061 extends Sequence2 {

  private final Fast mPrime = new Fast();
  private long mP = 2;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    final int p = Math.toIntExact(mP);
    // Mark smooth numbers by their prime supports, always allowing 2.
    final Z[] support = new Z[Math.addExact(p, 2)];
    support[1] = Z.ZERO;
    Z all = Z.ZERO;
    for (long q = 2; q == 2 || q * q < p; q = mPrime.nextPrime(q)) {
      final int prime = (int) q;
      all = all.setBit(prime);
      for (int j = 1; j <= (p + 1) / prime; ++j) {
        if (support[j] != null) {
          support[j * prime] = support[j].setBit(prime);
        }
      }
    }
    final Set<Z> pairs = new HashSet<>();
    for (int b = 2; b <= p + 1; b += 2) {
      final Z c = support[Math.abs(p - b)];
      if (support[b] != null && c != null) {
        pairs.add(support[b].or(c));
      }
    }
    // Cover one previously uncovered prime at each step.
    Set<Z> level = Collections.singleton(all);
    long k = 0;
    while (!level.isEmpty()) {
      ++k;
      final Set<Z> next = new HashSet<>();
      for (final Z missing : level) {
        final int bit = missing.getLowestSetBit();
        for (final Z pair : pairs) {
          if (pair.testBit(bit)) {
            final Z rest = missing.andNot(pair);
            if (rest.isZero()) {
              return Z.valueOf(k);
            }
            next.add(rest);
          }
        }
      }
      level = next;
    }
    throw new ArithmeticException("No cover for " + p);
  }
}
