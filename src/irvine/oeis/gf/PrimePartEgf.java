package irvine.oeis.gf;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * Exponential generating functions for prime-sized sets or cycles, ordered within each size.
 * @author Gregory Morse
 */
public class PrimePartEgf extends MemoryFunctionInt2Sequence<Z> {

  private final Fast mPrime = new Fast();
  private final boolean mDistinct;
  private final boolean mCycles;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param distinct allow each prime size at most once
   * @param cycles arrange each part cyclically
   */
  protected PrimePartEgf(final boolean distinct, final boolean cycles) {
    mDistinct = distinct;
    mCycles = cycles;
  }

  @Override
  protected Z compute(final int n, final int max) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n < 2 || max < 2) {
      return Z.ZERO;
    }
    final int p = (int) mPrime.prevPrime(Math.min(n, max) + 1L);
    // Take no part of size p, or select the first such part on p labels.
    final Z ways = Binomial.binomial(n, p).multiply(mCycles ? Functions.FACTORIAL.z(p - 1) : Z.ONE);
    return get(n, p - 1).add(ways.multiply(get(n - p, mDistinct ? p - 1 : p)));
  }

  @Override
  public Z next() {
    ++mN;
    return get(mN, mN);
  }
}
