package irvine.oeis;

import irvine.math.MemoryFunctionInt3;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts labeled partitions or permutations grouped by their block sizes.
 * @author Gregory Morse
 */
public class BlockSizeSequence extends LambdaSequence {

  /**
   * Total size of a specified block over all set partitions, with blocks sorted by size.
   * @param offset first sequence index
   * @param increasing whether to sort in increasing rather than decreasing order
   * @param rank one-based rank of the block
   */
  public BlockSizeSequence(final int offset, final boolean increasing, final int rank) {
    super(offset, new RankedSize(rank, increasing)::value);
  }

  /**
   * Counts block orderings, with equal-sized blocks ordered by least element.
   * @param offset first sequence index
   * @param blocks number of blocks
   * @param cycles whether to put a cyclic ordering on each block
   */
  public BlockSizeSequence(final int offset, final int blocks, final boolean cycles) {
    super(offset, new OrderedBlocks(blocks, cycles)::value);
  }

  private static final class RankedSize extends MemoryFunctionInt3<Z> {
    private final int mRank;
    private final int mStep;
    private RankedSize(final int rank, final boolean increasing) {
      mRank = rank;
      mStep = increasing ? 1 : -1;
    }

    private Z value(final long n) {
      final int k = Math.toIntExact(n);
      return get(k, mStep > 0 ? 1 : k, mRank);
    }

    @Override
    protected Z compute(final int n, final int size, final int rank) {
      if (n == 0) {
        return rank == 0 ? Z.ONE : Z.ZERO;
      }
      if (size == 0 || mStep > 0 && size > n || rank > n) {
        return Z.ZERO;
      }
      if (size > n) {
        return get(n, n, rank);
      }
      Z total = Z.ZERO;
      Z ways = Z.ONE;
      for (int j = 0; j <= n / size; ++j) {
        final int left = n - j * size;
        if (rank == 0) {
          total = total.add(ways.multiply(get(left, size + mStep, 0)));
        } else if (j >= rank) {
          total = total.add(ways.multiply(get(left, size + mStep, 0)).multiply(size));
        } else {
          total = total.add(ways.multiply(get(left, size + mStep, rank - j)));
        }
        ways = ways.multiply(Binomial.binomial(left, size)).divide(j + 1);
      }
      return total;
    }
  }

  private static final class OrderedBlocks extends MemoryFunctionInt3<Z> {
    private final int mBlocks;
    private final boolean mCycles;

    private OrderedBlocks(final int blocks, final boolean cycles) {
      mBlocks = blocks;
      mCycles = cycles;
    }

    private Z value(final long n) {
      final int k = Math.toIntExact(n);
      return get(k, k, mBlocks);
    }

    @Override
    protected Z compute(final int n, final int size, final int blocks) {
      if (n == 0 || blocks == 0) {
        return n == 0 && blocks == 0 ? Z.ONE : Z.ZERO;
      }
      if (size == 0 || blocks > n || (long) blocks * size < n) {
        return Z.ZERO;
      }
      if (size > n) {
        return get(n, n, blocks);
      }
      Z total = Z.ZERO;
      Z ways = Z.ONE;
      final Z perBlock = mCycles ? Functions.FACTORIAL.z(size - 1) : Z.ONE;
      for (int j = 0; j <= Math.min(blocks, n / size); ++j) {
        final int left = n - j * size;
        // Choose the positions occupied by size-s blocks. Within those
        // positions the order of the j blocks is already determined.
        total = total.add(Binomial.binomial(blocks, j).multiply(ways).multiply(get(left, size - 1, blocks - j)));
        ways = ways.multiply(Binomial.binomial(left, size)).multiply(perBlock).divide(j + 1);
      }
      return total;
    }
  }
}
