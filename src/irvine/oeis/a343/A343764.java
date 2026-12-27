package irvine.oeis.a343;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343764 a(n) is the number of primes p &lt;= prime(n) such that A007504(n) mod p is prime.
 * @author Gregory Morse
 */
public class A343764 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final List<Long> mPrimes = new ArrayList<>();
  private final boolean mDistinct;
  private long mP = 1;
  private Z mSum = Z.ZERO;

  /** Construct the sequence. */
  public A343764() {
    this(false);
  }

  /**
   * Construct the sequence.
   * @param distinct count each prime residue only once
   */
  protected A343764(final boolean distinct) {
    mDistinct = distinct;
  }

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    mPrimes.add(mP);
    mSum = mSum.add(mP);
    final Set<Long> seen = mDistinct ? new HashSet<>() : null;
    long count = 0;
    for (final long p : mPrimes) {
      final long r = mSum.mod(p);
      if (mPrime.isPrime(r) && (seen == null || seen.add(r))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
