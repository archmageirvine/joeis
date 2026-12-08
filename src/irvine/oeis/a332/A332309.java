package irvine.oeis.a332;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction2Sequence;

/**
 * A332309 Number of compositions (ordered partitions) of n into distinct parts where no part is a multiple of 3.
 * @author Gregory Morse
 */
public class A332309 extends MemoryFunction2Sequence<Long, Z> {

  private static final class Block {
    private final int mSize;
    private final int mSum;
    private final Z mCount;

    private Block(final int size, final int sum, final Z count) {
      mSize = size;
      mSum = sum;
      mCount = count;
    }
  }

  private final int mPeriod;
  private final List<Block> mBlocks = new ArrayList<>();
  private long mN = -1;

  /** Construct the sequence. */
  public A332309() {
    this(3);
  }

  protected A332309(final int period) {
    mPeriod = period;
    final int sum = period * (period - 1) / 2;
    final Z[][] sets = new Z[period][sum + 1];
    for (final Z[] row : sets) {
      Arrays.fill(row, Z.ZERO);
    }
    sets[0][0] = Z.ONE;
    for (int p = 1; p < period; ++p) {
      for (int k = p; k > 0; --k) {
        for (int n = p; n <= sum; ++n) {
          sets[k][n] = sets[k][n].add(sets[k - 1][n - p]);
        }
      }
    }
    for (int k = 0; k < sets.length; ++k) {
      for (int n = 0; n <= sum; ++n) {
        if (!sets[k][n].isZero()) {
          mBlocks.add(new Block(k, n, sets[k][n]));
        }
      }
    }
  }

  private long minimum(final long k) {
    final long q = k / (mPeriod - 1);
    final long r = k % (mPeriod - 1);
    return q * q * (mPeriod * (mPeriod - 1L) / 2) + q * r * mPeriod + r * (r + 1) / 2;
  }

  @Override
  protected Z compute(final Long n, final Long k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z result = Z.ZERO;
    // Choose the occupied parts in the initial period. Subtract the
    // period from each other part to obtain the same counting problem.
    for (final Block block : mBlocks) {
      final long length = k - block.mSize;
      if (length >= 0) {
        final long rest = n - block.mSum - mPeriod * length;
        if (rest >= minimum(length)) {
          result = result.add(block.mCount.multiply(get(rest, length)));
        }
      }
    }
    return result;
  }

  @Override
  public Z next() {
    ++mN;
    Z result = Z.ZERO;
    for (long k = 0; minimum(k) <= mN; ++k) {
      result = result.add(get(mN, k).multiply(Functions.FACTORIAL.z(k)));
    }
    return result;
  }
}
