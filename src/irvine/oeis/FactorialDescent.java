package irvine.oeis;

import irvine.math.MemoryFunctionInt3;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Descend by subtracting the factorial digit sum, one factorial interval at a time.
 * @author Gregory Morse
 */
public final class FactorialDescent {

  private static final class Block {
    private int mSkip;
    private Z mCount = Z.ZERO;
    private Z mEven = Z.ZERO;
    private Z mLeast;
  }

  // In a block of k! integers only the sum of the fixed higher digits matters.
  // Enter skip places below its top and report the overshoot into the next block.
  private final MemoryFunctionInt3<Block> mBlocks = new MemoryFunctionInt3<>() {
    @Override
    protected Block compute(final int k, final int sum, final int skip) {
      final Block b = new Block();
      if (k == 2) {
        if (skip >= 2) {
          b.mSkip = skip - 2;
        } else {
          // Either low digit maps to -sum relative to the even block origin.
          b.mSkip = sum - 1;
          b.mCount = Z.ONE;
          b.mEven = (sum & 1) == 0 ? Z.ONE : Z.ZERO;
          b.mLeast = Z.valueOf(1 - skip);
        }
      } else {
        b.mSkip = skip;
        for (int d = k - 1; d >= 0; --d) {
          final Block part = get(k - 1, sum + d, b.mSkip);
          b.mSkip = part.mSkip;
          b.mCount = b.mCount.add(part.mCount);
          b.mEven = b.mEven.add(part.mEven);
          if (part.mLeast != null) {
            b.mLeast = Functions.FACTORIAL.z(k - 1).multiply(d).add(part.mLeast);
          }
        }
      }
      return b;
    }
  };

  /** Statistics by leading factorial digit. */
  public enum Statistic {
    /** Number of steps. */
    COUNT,
    /** Number of even landing positions. */
    EVEN,
    /** Smallest visited value. */
    MIN,
    /** Largest visited value. */
    MAX
  }

  /**
   * Statistics between (n+1)!-1 (included) and n!-1 (excluded).
   * @param n number of digits
   * @param statistic desired statistic
   * @return entries for leading digits 1 through n
   */
  public Z[] row(final int n, final Statistic statistic) {
    final Z[] row = new Z[n];
    if (n == 1) {
      // The sole step is from 1 to 0.
      row[0] = Z.ONE;
    } else {
      int skip = 0;
      for (int d = n; d > 0; --d) {
        final Block b = mBlocks.get(n, d, skip);
        switch (statistic) {
          case MIN:
            row[d - 1] = Functions.FACTORIAL.z(n).multiply(d).add(b.mLeast);
            break;
          case MAX:
            row[d - 1] = Functions.FACTORIAL.z(n).multiply(d + 1).subtract(skip + 1);
            break;
          case EVEN:
            row[d - 1] = b.mEven;
            break;
          default:
            row[d - 1] = b.mCount;
        }
        skip = b.mSkip;
      }
    }
    return row;
  }
}
