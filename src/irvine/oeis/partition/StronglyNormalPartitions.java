package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts multiset partitions of multisets with nonincreasing positive multiplicities.
 * @author Gregory Morse
 */
public class StronglyNormalPartitions extends Sequence0 {

  /** Condition on each block. */
  protected enum Block {
    /** Odd cardinality. */
    ODD,
    /** Consecutive support. */
    GAPLESS,
    /** Consecutive support starting at one. */
    INITIAL
  }

  private final Block mBlock;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param block the allowed blocks
   */
  protected StronglyNormalPartitions(final Block block) {
    mBlock = block;
  }

  private boolean accept(final int[] part) {
    if (mBlock == Block.ODD) {
      return (Arrays.stream(part).sum() & 1) != 0;
    }
    int last = -1;
    for (int k = 0; k < part.length; ++k) {
      if (part[k] != 0) {
        if (k != last + 1 && (last >= 0 || mBlock == Block.INITIAL)) {
          return false;
        }
        last = k;
      }
    }
    return true;
  }

  private static boolean fits(final int[] state, final int[] part) {
    for (int k = 0; k < state.length; ++k) {
      if (part[k] > state[k]) {
        return false;
      }
    }
    return true;
  }

  private Z count(final int[] multiplicities) {
    int size = 1;
    for (final int m : multiplicities) {
      size = Math.multiplyExact(size, m + 1);
    }
    final int[][] states = new int[size][multiplicities.length];
    for (int k = 1; k < size; ++k) {
      int t = k;
      for (int j = 0; j < multiplicities.length; ++j) {
        states[k][j] = t % (multiplicities[j] + 1);
        t /= multiplicities[j] + 1;
      }
    }
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    // Each distinct block contributes a geometric factor in the multiplicity variables.
    for (int k = 1; k < size; ++k) {
      if (accept(states[k])) {
        for (int j = k; j < size; ++j) {
          if (fits(states[j], states[k])) {
            counts[j] = counts[j].add(counts[j - k]);
          }
        }
      }
    }
    return counts[size - 1];
  }

  @Override
  public Z next() {
    final IntegerPartition partitions = new IntegerPartition(++mN);
    Z total = Z.ZERO;
    int[] partition;
    while ((partition = partitions.next()) != null) {
      total = total.add(count(partition));
    }
    return total;
  }
}
