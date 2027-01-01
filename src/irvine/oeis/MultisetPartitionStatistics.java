package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Statistics of unordered multiset partitions with prescribed multiplicities.
 * @author Gregory Morse
 */
public class MultisetPartitionStatistics extends AbstractSequence {
  /** Statistic of the partition. */
  protected enum Statistic {
    /** The block supports have connected union. */
    CONNECTED,
    /** The incidence graph is a tree. */
    TREE,
    /** The incidence graph is a tree and distinct blocks are incomparable. */
    TREE_ANTICHAIN,
    /** No letter is in all blocks. */
    EMPTY_INTERSECTION,
    /** Count the distinct multisets of normalized blocks. */
    TYPES,
    /** Count them with weakly decreasing positive multiplicities in each block. */
    STRONG_TYPES,
    /** Two supports interleave. */
    CROSSING,
    /** Recursive partitions of the parts. */
    TREE_PARTITIONS,
    /** Recursive partitions ending in singletons. */
    COMPLETE,
    /** Recursive partitions with unordered subtrees. */
    ORDERLESS,
    /** Chains of proper coarsenings. */
    BALANCED,
    /** Longest chains of proper coarsenings. */
    DEEPEST
  }

  private final Statistic mStatistic;
  private enum Source {
    HEINZ, SIGNATURE, PARTITIONS
  }

  private final Source mSource;
  private int mN;

  /**
   * Choose the statistic and how the multiplicities are obtained.
   * @param offset first sequence index
   * @param statistic partition statistic
   * @param heinz use the prime-index multiplicities of the index
   */
  protected MultisetPartitionStatistics(final int offset, final Statistic statistic, final boolean heinz) {
    super(offset);
    mN = offset - 1;
    mStatistic = statistic;
    mSource = heinz ? Source.HEINZ : Source.PARTITIONS;
  }

  /**
   * Use the exponents in the prime factorization as multiplicities.
   * @param offset first sequence index
   * @param statistic partition statistic
   */
  protected MultisetPartitionStatistics(final int offset, final Statistic statistic) {
    super(offset);
    mN = offset - 1;
    mStatistic = statistic;
    mSource = Source.SIGNATURE;
  }

  private static boolean fits(final int[] a, final int[] b) {
    for (int j = 0; j < a.length; ++j) {
      if (a[j] > b[j]) {
        return false;
      }
    }
    return true;
  }

  private static boolean interleaves(final int first, final int second) {
    // Greedily take the smallest available letter at each of the four positions.
    final int b = second & -(Integer.lowestOneBit(first) << 1);
    final int c = b == 0 ? 0 : first & -(Integer.lowestOneBit(b) << 1);
    return c != 0 && (second & -(Integer.lowestOneBit(c) << 1)) != 0;
  }

  private final class Counter {
    private final int[][] mDigits;
    private final int[] mStride;
    private final boolean mBinary;
    private final int[] mSupport;
    private final int[] mBlocks;
    private final int mFull;
    private final Set<String> mTypes = new HashSet<>();

    private Counter(final int[] p) {
      int size = 1;
      int weight = 0;
      mStride = new int[p.length];
      boolean binary = true;
      for (int j = 0; j < p.length; ++j) {
        final int term = p[j];
        mStride[j] = size;
        size = Math.multiplyExact(size, term + 1);
        weight = Math.addExact(weight, term);
        binary &= term == 1;
      }
      mBinary = binary;
      mFull = (1 << p.length) - 1;
      mBlocks = new int[weight];
      mSupport = new int[size];
      mDigits = new int[size][p.length];
      for (int k = 1; k < size; ++k) {
        int t = k;
        for (int j = 0; j < p.length; ++j) {
          mDigits[k][j] = t % (p[j] + 1);
          t /= p[j] + 1;
          if (mDigits[k][j] != 0) {
            mSupport[k] |= 1 << j;
          }
        }
      }
    }

    private boolean connected(final int length) {
      if (length == 0) {
        return mStatistic == Statistic.CONNECTED;
      }
      int union = mSupport[mBlocks[0]];
      int old;
      do {
        old = union;
        for (int k = 1; k < length; ++k) {
          final int s = mSupport[mBlocks[k]];
          if ((union & s) != 0) {
            union |= s;
          }
        }
      } while (old != union && union != mFull);
      return union == mFull;
    }

    private boolean accept(final int length) {
      switch (mStatistic) {
        case CONNECTED:
          return connected(length);
        case TREE:
        case TREE_ANTICHAIN:
          int density = -Integer.bitCount(mFull);
          for (int k = 0; k < length; ++k) {
            density += Integer.bitCount(mSupport[mBlocks[k]]) - 1;
          }
          return density == -1 && connected(length);
        case EMPTY_INTERSECTION:
          int common = mFull;
          for (int k = 0; k < length; ++k) {
            common &= mSupport[mBlocks[k]];
          }
          return common == 0;
        case CROSSING:
          for (int i = 0; i < length; ++i) {
            final int a = mSupport[mBlocks[i]];
            for (int j = 0; j < i; ++j) {
              final int b = mSupport[mBlocks[j]];
              if (interleaves(a, b) || interleaves(b, a)) {
                return true;
              }
            }
          }
          return false;
        default:
          final String[] types = new String[length];
          for (int k = 0; k < length; ++k) {
            final StringBuilder type = new StringBuilder();
            int previous = Integer.MAX_VALUE;
            for (final int d : mDigits[mBlocks[k]]) {
              if (d != 0) {
                if (mStatistic == Statistic.STRONG_TYPES && d > previous) {
                  return false;
                }
                type.append(d).append(',');
                previous = d;
              }
            }
            types[k] = type.toString();
          }
          Arrays.sort(types);
          return mTypes.add(Arrays.toString(types));
      }
    }

    private boolean comparable(final int block, final int length) {
      for (int k = 0; k < length; ++k) {
        final int old = mBlocks[k];
        if (old != block && (fits(mDigits[old], mDigits[block]) || fits(mDigits[block], mDigits[old]))) {
          return true;
        }
      }
      return false;
    }

    private int predecessor(final int block, final int remaining) {
      if (mBinary) {
        return (block - 1) & remaining;
      }
      int low = 0;
      for (int j = 0; j < mStride.length; ++j) {
        if (mDigits[block][j] > 0) {
          return block - mStride[j] + low;
        }
        low += mDigits[remaining][j] * mStride[j];
      }
      return 0;
    }

    private Z weight(final int length) {
      switch (mStatistic) {
        case BALANCED:
        case DEEPEST:
          // Each distinct block becomes one letter of the next multiset.
          if (length == mBlocks.length) {
            return mStatistic == Statistic.BALANCED || length <= 2 ? Z.ONE : Z.ZERO;
          }
          if (length < 2 || (mStatistic == Statistic.DEEPEST && length != mBlocks.length - 1)) {
            return Z.ZERO;
          }
          final int[] freq = new int[length];
          int j = -1;
          for (int i = 0; i < length; ++i) {
            if (i == 0 || mBlocks[i] != mBlocks[i - 1]) {
              ++j;
            }
            ++freq[j];
          }
          return trees(Arrays.copyOf(freq, j + 1));
        case TREE_PARTITIONS:
        case COMPLETE:
        case ORDERLESS:
          if (length <= 1) {
            return mStatistic == Statistic.COMPLETE && mBlocks.length > 1 ? Z.ZERO : Z.ONE;
          }
          Z product = Z.ONE;
          for (int start = 0, end; start < length; start = end) {
            end = start + 1;
            while (end < length && mBlocks[end] == mBlocks[start]) {
              ++end;
            }
            final Z choices = trees(mDigits[mBlocks[start]]);
            final int copies = end - start;
            // Equal parts receive either a multiset or a tuple of subtrees.
            product = product.multiply(mStatistic == Statistic.ORDERLESS
              ? Binomial.binomial(choices.add(copies - 1), copies) : choices.pow(copies));
          }
          return product;
        default:
          return accept(length) ? Z.ONE : Z.ZERO;
      }
    }

    private Z count(final int remaining, final int minimum, final int length) {
      if (remaining == 0) {
        return weight(length);
      }
      Z total = Z.ZERO;
      // Traverse only submultisets of the remaining letters.
      for (int block = remaining; block >= minimum; block = predecessor(block, remaining)) {
        if (mStatistic != Statistic.TREE_ANTICHAIN || !comparable(block, length)) {
          mBlocks[length] = block;
          total = total.add(count(remaining - block, block, length + 1));
        }
      }
      return total;
    }
  }

  private final Map<String, Z> mCache = new HashMap<>();

  private Z trees(final int[] p) {
    final int[] parts = Arrays.stream(p).filter(v -> v != 0).sorted().toArray();
    final String key = Arrays.toString(parts);
    final Z cached = mCache.get(key);
    if (cached != null) {
      return cached;
    }
    final Z result = count(parts);
    mCache.put(key, result);
    return result;
  }

  private Z count(final int[] p) {
    if (mStatistic == Statistic.CROSSING && p.length < 4) {
      return Z.ZERO;
    }
    final Counter counter = new Counter(p);
    return counter.count(counter.mDigits.length - 1, 1, 0);
  }

  @Override
  public Z next() {
    mN = Math.incrementExact(mN);
    if (mSource == Source.SIGNATURE) {
      final FactorSequence fs = Jaguar.factor(mN);
      return trees(Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray());
    }
    if (mSource == Source.HEINZ) {
      return count(HeinzPartitionSequence.partition(mN));
    }
    Z total = Z.ZERO;
    final IntegerPartition partitions = new IntegerPartition(mN);
    int[] p;
    while ((p = partitions.next()) != null) {
      total = total.add(count(p));
    }
    return total;
  }
}
