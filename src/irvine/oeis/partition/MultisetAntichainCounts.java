package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.partition.IntegerComposition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Permutation;

/**
 * Counts antichains of multisets with a prescribed join or multiset union.
 * @author Gregory Morse
 */
public class MultisetAntichainCounts extends Sequence0 {
  /** Choice of multiplicities and restrictions on the blocks. */
  protected enum Mode {
    /** Connected join, with arbitrary positive multiplicities. */
    NORMAL_JOIN,
    /** Connected join, with weakly decreasing multiplicities. */
    STRONG_JOIN,
    /** Connected join, counted up to permutation of the letters. */
    UNLABELED_JOIN,
    /** All antichains with prescribed multiset union. */
    UNION,
    /** All strict antichains with prescribed multiset union. */
    UNION_STRICT,
    /** All antichains of sets with prescribed multiset union. */
    UNION_SET,
    /** All strict antichains of sets with prescribed multiset union. */
    UNION_STRICT_SET,
    /** All connected multiset partitions. */
    CONNECTED_PARTITION,
    /** Connected antichains with prescribed multiset union. */
    CONNECTED_UNION,
    /** Connected union with no repeated blocks. */
    STRICT_UNION,
    /** Connected union of blocks that are sets. */
    SET_UNION
  }

  private final Mode mMode;
  private int mN = -1;

  /**
   * Choose the statistic.
   * @param mode the multiplicity and block restrictions
   */
  protected MultisetAntichainCounts(final Mode mode) {
    mMode = mode;
  }

  private boolean join() {
    return mMode == Mode.NORMAL_JOIN || mMode == Mode.STRONG_JOIN || mMode == Mode.UNLABELED_JOIN;
  }

  private boolean strict() {
    return mMode == Mode.STRICT_UNION || mMode == Mode.UNION_STRICT || mMode == Mode.UNION_STRICT_SET;
  }

  private boolean sets() {
    return mMode == Mode.SET_UNION || mMode == Mode.UNION_SET || mMode == Mode.UNION_STRICT_SET;
  }

  private boolean requiresConnection() {
    return mMode != Mode.UNION && mMode != Mode.UNION_STRICT && mMode != Mode.UNION_SET && mMode != Mode.UNION_STRICT_SET;
  }

  private final class Counter {
    private final int[][] mDigits;
    private final int[] mSupport;
    private final boolean[] mSet;
    private final int[] mStride;
    private final int[] mBlocks;
    private final int mFull;
    private final List<int[]> mActions = new ArrayList<>();

    private Counter(final int[] p) {
      int size = 1;
      mStride = new int[p.length];
      for (int j = 0; j < p.length; ++j) {
        mStride[j] = size;
        size = Math.multiplyExact(size, p[j] + 1);
      }
      mDigits = new int[size][p.length];
      mSupport = new int[size];
      mSet = new boolean[size];
      mBlocks = new int[size];
      mFull = (1 << p.length) - 1;
      for (int k = 1; k < size; ++k) {
        int t = k;
        mSet[k] = true;
        for (int j = 0; j < p.length; ++j) {
          final int d = t % (p[j] + 1);
          mDigits[k][j] = d;
          t /= p[j] + 1;
          if (d != 0) {
            mSupport[k] |= 1 << j;
            mSet[k] &= d == 1;
          }
        }
      }
      if (mMode == Mode.UNLABELED_JOIN) {
        final Permutation permutations = new Permutation(p.length);
        permutations.next(); // The identity cannot give a smaller representative.
        int[] permutation;
        while ((permutation = permutations.next()) != null) {
          boolean preserves = true;
          for (int j = 0; j < p.length; ++j) {
            preserves &= p[j] == p[permutation[j]];
          }
          if (preserves) {
            final int[] image = new int[size];
            for (int k = 1; k < size; ++k) {
              for (int j = 0; j < p.length; ++j) {
                image[k] += mDigits[k][j] * mStride[permutation[j]];
              }
            }
            mActions.add(image);
          }
        }
      }
    }

    private boolean subset(final int a, final int b) {
      for (int j = 0; j < mStride.length; ++j) {
        if (mDigits[a][j] > mDigits[b][j]) {
          return false;
        }
      }
      return true;
    }

    private int merge(final int a, final int b) {
      int out = 0;
      for (int j = 0; j < mStride.length; ++j) {
        out += Math.max(mDigits[a][j], mDigits[b][j]) * mStride[j];
      }
      return out;
    }

    private boolean connected(final int length) {
      int closure = mSupport[mBlocks[0]];
      int previous;
      do {
        previous = closure;
        for (int j = 1; j < length; ++j) {
          final int support = mSupport[mBlocks[j]];
          if ((closure & support) != 0) {
            closure |= support;
          }
        }
      } while (closure != previous && closure != mFull);
      return closure == mFull;
    }

    private boolean canonical(final int length) {
      if (mActions.isEmpty()) {
        return true;
      }
      final int[] transformed = new int[length];
      for (final int[] map : mActions) {
        for (int k = 0; k < length; ++k) {
          transformed[k] = map[mBlocks[k]];
        }
        Arrays.sort(transformed);
        for (int k = 0; k < length; ++k) {
          if (transformed[k] < mBlocks[k]) {
            return false;
          }
          if (transformed[k] > mBlocks[k]) {
            break;
          }
        }
      }
      return true;
    }

    private boolean compatible(final int block, final int length) {
      if (mMode != Mode.CONNECTED_PARTITION) {
        for (int k = 0; k < length; ++k) {
          final int old = mBlocks[k];
          if (old != block && (subset(old, block) || subset(block, old))) {
            return false;
          }
        }
      }
      return true;
    }

    private Z joins(final int at, final int minimum, final int length) {
      final int full = mDigits.length - 1;
      Z total = at == full && connected(length) && canonical(length) ? Z.ONE : Z.ZERO;
      for (int block = minimum; block <= full; ++block) {
        if (compatible(block, length)) {
          mBlocks[length] = block;
          total = total.add(joins(merge(at, block), block + 1, length + 1));
        }
      }
      return total;
    }

    private Z unions(final int remaining, final int minimum, final int length) {
      if (remaining == 0) {
        return !requiresConnection() || connected(length) ? Z.ONE : Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int block = minimum; block <= remaining; ++block) {
        if ((!sets() || mSet[block]) && subset(block, remaining) && compatible(block, length)) {
          mBlocks[length] = block;
          total = total.add(unions(remaining - block, strict() ? block + 1 : block, length + 1));
        }
      }
      return total;
    }
  }

  private static int[] multiplicities(final int[] partition) {
    final int[] counts = new int[partition.length];
    int last = -1;
    int groups = 0;
    // IntegerPartition lists parts in decreasing order.
    for (final int part : partition) {
      if (part != last) {
        last = part;
        ++groups;
      }
      ++counts[groups - 1];
    }
    return Arrays.copyOf(counts, groups);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    if (mMode == Mode.NORMAL_JOIN) {
      for (int k = 1; k <= mN; ++k) {
        final IntegerComposition comp = new IntegerComposition(mN, k);
        int[] p;
        while ((p = comp.next()) != null) {
          total = total.add(new Counter(p).joins(0, 1, 0));
        }
      }
    } else {
      final IntegerPartition partitions = new IntegerPartition(mN);
      int[] p;
      while ((p = partitions.next()) != null) {
        if (join()) {
          total = total.add(new Counter(p).joins(0, 1, 0));
        } else {
          final Counter counter = new Counter(multiplicities(p));
          total = total.add(counter.unions(counter.mDigits.length - 1, 1, 0));
        }
      }
    }
    return total;
  }
}
