package irvine.oeis.a007;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007416 The minimal numbers: sequence A005179 arranged in increasing order.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A007416 extends Sequence1 {

  private static final class Signature {
    private final Z mValue;
    private final Z mPrefixDivisors;
    private final int mLastPrime;
    private final int mLastExponent;
    private final int mMaxExponent;

    private Signature(final Z value, final Z prefixDivisors, final int lastPrime, final int lastExponent, final int maxExponent) {
      mValue = value;
      mPrefixDivisors = prefixDivisors;
      mLastPrime = lastPrime;
      mLastExponent = lastExponent;
      mMaxExponent = maxExponent;
    }
  }

  private final Fast mPrime = new Fast();
  private final List<Long> mPrimes = new ArrayList<>(List.of(2L));
  private final Map<Z, Integer> mMinLength = new HashMap<>();
  private final PriorityQueue<Signature> mQueue = new PriorityQueue<>(Comparator.comparing(s -> s.mValue));
  {
    mQueue.add(new Signature(Z.ONE, Z.ONE, -1, 0, 0));
  }

  private long prime(final int k) {
    if (k == mPrimes.size()) {
      mPrimes.add(mPrime.nextPrime(mPrimes.get(k - 1)));
    }
    return mPrimes.get(k);
  }

  @Override
  public Z next() {
    // Enumerate A025487 with the divisor counts carried along. The last prime
    // is either appended or incremented, so every signature has one parent.
    while (true) {
      final Signature s = mQueue.remove();
      final Z divisors = s.mPrefixDivisors.multiply(s.mLastExponent + 1L);
      if (s.mLastExponent < s.mMaxExponent) {
        mQueue.add(new Signature(s.mValue.multiply(prime(s.mLastPrime)), s.mPrefixDivisors,
          s.mLastPrime, s.mLastExponent + 1, s.mMaxExponent));
      }
      final int k = s.mLastPrime + 1;
      final Integer oldLength = mMinLength.get(divisors);
      // A smaller prefix with the same divisor count and at most k primes is
      // coprime to every possible suffix on the remaining primes. Replacing
      // the prefix preserves the total divisor count and lowers the product.
      if (oldLength == null || k < oldLength) {
        mMinLength.put(divisors, k);
        mQueue.add(new Signature(s.mValue.multiply(prime(k)), divisors,
          k, 1, k == 0 ? Integer.MAX_VALUE : s.mLastExponent));
      }
      // The least integer with a given divisor count is among these signatures.
      if (oldLength == null) {
        return s.mValue;
      }
    }
  }
}
