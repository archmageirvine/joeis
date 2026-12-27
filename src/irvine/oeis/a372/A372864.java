package irvine.oeis.a372;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A372864 Numbers k such that A372720(k) = 0.
 * @author Gregory Morse
 */
public class A372864 extends Sequence1 {

  private static final int BLOCK_SIZE = 4096;
  private final SegmentedMultiplicativeSieve mRadical = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> p);
  private final SegmentedMultiplicativeSieve mDivisors = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> e + 1);
  private long mN = 0;
  private int mPosition = BLOCK_SIZE;

  private static long count(long bound, final Z[] primes, final int index, final long cap) {
    if (index == primes.length || bound == 1) {
      return 1;
    }
    final long p = primes[index].longValueExact();
    long sum = 0;
    do {
      sum += count(bound, primes, index + 1, cap - sum);
      if (sum >= cap || bound < p) {
        return sum;
      }
      bound /= p;
    } while (true);
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (mPosition == BLOCK_SIZE) {
        mRadical.sieve(mN, 1);
        mDivisors.sieve(mN, 1);
        mPosition = 0;
      }
      final long radical = mRadical.value(mPosition);
      final long tau = mDivisors.value(mPosition++);
      final long bound = mN / radical;
      // Same-support numbers are radical times a product of its primes.
      if (bound >= tau && count(bound, Jaguar.factor(radical).toZArray(), 0, tau + 1) == tau) {
        return Z.valueOf(mN);
      }
    }
  }
}
