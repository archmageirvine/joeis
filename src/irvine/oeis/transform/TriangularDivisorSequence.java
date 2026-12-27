package irvine.oeis.transform;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Sequences selected by triangular divisors or divisor counts of triangular numbers.
 * @author Gregory Morse
 */
public class TriangularDivisorSequence extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 14;
  private final Rule mRule;
  private final long[] mBlock;
  private long mN = 0;

  /**
   * Selection rules for the two kinds of candidates.
   */
  protected enum Rule {
    NONE, UNIQUE_PROPER, TRIANGULAR_SUM, DIVIDING_SUM, TRIANGULAR_TAU, EQUAL_TAU_INDEX, EQUAL_TAU_VALUE
  }

  /**
   * Construct the sequence.
   * @param rule selection rule
   */
  protected TriangularDivisorSequence(final Rule rule) {
    mRule = rule;
    mBlock = rule.ordinal() <= Rule.DIVIDING_SUM.ordinal() ? new long[BLOCK_SIZE] : null;
  }

  private static boolean isTriangular(final long n) {
    return Z.valueOf(n).multiply(8).add(1).isSquare();
  }

  private static long tau(final long n) {
    return (n & 1) == 0 ? Functions.SIGMA0.l(n / 2) * Functions.SIGMA0.l(n + 1)
      : Functions.SIGMA0.l(n) * Functions.SIGMA0.l((n + 1) / 2);
  }

  private void buildBlock(final long low) {
    final long high = low + BLOCK_SIZE - 1;
    final boolean sum = mRule == Rule.TRIANGULAR_SUM || mRule == Rule.DIVIDING_SUM;
    Arrays.fill(mBlock, sum ? 1 : 0);
    for (long k = 2, t = 3; t <= high; t += ++k) {
      final long minimum = mRule == Rule.UNIQUE_PROPER ? 2 * t : t;
      final long start = Math.max(minimum, ((low - 1) / t + 1) * t);
      for (long n = start; n <= high; n += t) {
        mBlock[(int) (n - low)] += sum ? t : 1;
      }
    }
  }

  @Override
  public Z next() {
    if (mBlock != null) {
      while (true) {
        final int pos = (int) (mN++ % BLOCK_SIZE);
        if (pos == 0) {
          buildBlock(mN);
        }
        final long value = mBlock[pos];
        if (mRule == Rule.NONE && value == 0
          || mRule == Rule.UNIQUE_PROPER && value == 1
          || mRule == Rule.TRIANGULAR_SUM && value > 1 && isTriangular(value)
          || mRule == Rule.DIVIDING_SUM && value > 1 && mN % value == 0) {
          return Z.valueOf(mN);
        }
      }
    }
    while (true) {
      final long t = tau(++mN);
      if (mRule == Rule.TRIANGULAR_TAU ? isTriangular(t) : t == tau(mN + 1)) {
        return mRule == Rule.EQUAL_TAU_INDEX ? Z.valueOf(mN) : Functions.TRIANGULAR.z(mN);
      }
    }
  }
}
