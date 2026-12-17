package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * Total multiplicity of the smallest or largest part in partitions into primes.
 * @author Gregory Morse
 */
public class PrimePartitionMultiplicity extends MemoryFunctionInt2Sequence<Z> {

  private final Fast mPrime = new Fast();
  private final boolean mSmallest;
  private final int mFirst;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param smallest count smallest rather than largest parts
   * @param odd restrict to odd primes
   */
  protected PrimePartitionMultiplicity(final boolean smallest, final boolean odd) {
    super(1);
    mSmallest = smallest;
    mFirst = odd ? 3 : 2;
  }

  // Count partitions with p as a lower or upper bound, respectively.
  @Override
  protected Z compute(final int n, final int p) {
    if (n == 0) {
      return Z.ONE;
    }
    if (p < mFirst || n < mFirst || (mSmallest && p > n)) {
      return Z.ZERO;
    }
    if (p > n) {
      return get(n, (int) mPrime.prevPrime(n + 1L));
    }
    final Z without = mSmallest ? get(n, (int) mPrime.nextPrime(p))
      : p == mFirst ? Z.ZERO : get(n, (int) mPrime.prevPrime(p));
    return without.add(get(n - p, p));
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int p = mFirst; p <= mN; p = (int) mPrime.nextPrime(p)) {
      // Mark one occurrence by removing it and all preceding copies of p.
      for (int k = mN - p; k >= 0; k -= p) {
        sum = sum.add(get(k, p));
      }
    }
    return sum;
  }
}
