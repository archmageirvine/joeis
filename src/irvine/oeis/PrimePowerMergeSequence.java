package irvine.oeis;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Sorted prime powers with prescribed streams of prime bases and positive exponents.
 * @author Gregory Morse
 */
public class PrimePowerMergeSequence extends Sequence1 {

  private static class Power {
    private final Z mPrime;
    private final long mIndex;
    private final Z mValue;

    Power(final Z prime, final long index, final Z value) {
      mPrime = prime;
      mIndex = index;
      mValue = value;
    }
  }

  private final Sequence mPrimes;
  private final MemorySequence mExponents;
  private final PriorityQueue<Power> mQueue = new PriorityQueue<>(Comparator.comparing(p -> p.mValue));
  private Power mFirst;

  /**
   * Construct the prime power stream.
   * @param primes increasing prime bases
   * @param exponents strictly increasing positive exponents
   */
  public PrimePowerMergeSequence(final Sequence primes, final Sequence exponents) {
    mPrimes = primes;
    mExponents = MemorySequence.cachedSequence(exponents);
  }

  private Power first() {
    final Z prime = mPrimes.next();
    return new Power(prime, 0, prime.pow(mExponents.a(0)));
  }

  @Override
  public Z next() {
    if (mFirst == null) {
      mFirst = first();
    }
    final Power power;
    if (mQueue.isEmpty() || mFirst.mValue.compareTo(mQueue.peek().mValue) < 0) {
      // The least power of the next unused base bounds all later bases.
      power = mFirst;
      mFirst = first();
    } else {
      power = mQueue.remove();
    }
    final long i = power.mIndex + 1;
    final Z gap = mExponents.a(i).subtract(mExponents.a(power.mIndex));
    mQueue.add(new Power(power.mPrime, i, power.mValue.multiply(power.mPrime.pow(gap))));
    return power.mValue;
  }
}
