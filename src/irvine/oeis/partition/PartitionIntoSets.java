package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.Permutation;

/**
 * Test whether parts can be grouped into nonempty sets subject to a constraint on the blocks.
 * @author Gregory Morse
 */
public class PartitionIntoSets extends AbstractSequence {

  /** Restriction on blocks. */
  protected enum Rule { DISTINCT, DISTINCT_SUMS, EQUAL_SUMS }

  /** Interpretation of an integer partition. */
  protected enum Input { PARTS, MULTIPLICITIES, COMPOSITIONS }

  private final Rule mRule;
  private final Input mInput;
  private final boolean mAccept;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param rule block constraint
   * @param input interpretation of the parts
   * @param accept count successes rather than failures
   */
  protected PartitionIntoSets(final int offset, final Rule rule, final Input input, final boolean accept) {
    super(offset);
    mRule = rule;
    mInput = input;
    mAccept = accept;
    mN = offset - 1;
  }

  private boolean valid(final long[] sums, final long target) {
    for (int i = 0; i < sums.length; ++i) {
      if (sums[i] == 0 || (mRule == Rule.EQUAL_SUMS && sums[i] != target)) {
        return false;
      }
      if (mRule != Rule.EQUAL_SUMS) {
        for (int j = 0; j < i; ++j) {
          if (sums[i] == sums[j]) {
            return false;
          }
        }
      }
    }
    return true;
  }

  // Place equal parts in distinct blocks in increasing order. Blocks with the
  // same partial value are interchangeable before placing a new part.
  private boolean place(final int[] parts, final int pos, final int start, final long[] sums, final long target) {
    if (pos == parts.length) {
      return valid(sums, target);
    }
    final boolean repeat = pos + 1 < parts.length && parts[pos + 1] == parts[pos];
    outer:
    for (int i = start; i < sums.length; ++i) {
      final long old = sums[i];
      if (mRule == Rule.EQUAL_SUMS && old + parts[pos] > target) {
        continue;
      }
      for (int j = start; j < i; ++j) {
        if (sums[j] == old) {
          continue outer;
        }
      }
      sums[i] = old + parts[pos];
      if (place(parts, pos + 1, repeat ? i + 1 : 0, sums, target)) {
        return true;
      }
      sums[i] = old;
    }
    return false;
  }

  // Equal blocks form a group. Placing d copies of the next label
  // splits each group into those containing the label and the rest.
  private static boolean split(final int[] freq, final int pos, final int[][] groups, final int size,
                               final int index, final int used, final int copies, final int free) {
    if (index == size) {
      if (copies > free) {
        return false;
      }
      if (used == 0) {
        return true;
      }
      if (pos == 0) {
        return false;
      }
      // Each remaining label can separate at most its minority count
      // of blocks. Every group must ultimately split into singletons.
      int needed = 0;
      for (int j = 0; j < used; ++j) {
        needed += groups[pos][j] - 1;
      }
      final int blocks = groups[freq.length][0];
      final int nextFree = blocks - needed - used;
      for (int j = pos - 1; j >= 0 && needed > 0; --j) {
        needed -= Math.min(freq[j], blocks - freq[j]);
      }
      if (needed > 0) {
        return false;
      }
      return split(freq, pos - 1, groups, used, 0, 0, freq[pos - 1], nextFree);
    }
    final int m = groups[pos + 1][index];
    for (int take = Math.min(m, copies); take >= 0; --take) {
      if (index == size - 1 && copies - take > free) {
        break;
      }
      int next = used;
      if (take > 1) {
        groups[pos][next++] = take;
      }
      if (m - take > 1) {
        groups[pos][next++] = m - take;
      }
      if (split(freq, pos, groups, size, index + 1, next, copies - take, free)) {
        return true;
      }
    }
    return false;
  }

  private static boolean distinct(final int[] freq, final int length) {
    Arrays.sort(freq);
    final int max = freq[freq.length - 1];
    if (max > length - max + 1) {
      return false;
    }
    final int[][] groups = new int[freq.length + 1][length];
    for (int b = max; b <= length; ++b) {
      // After complementing common labels, at most one block can be
      // empty and at most one per label can have size one.
      int weight = 0;
      int types = 0;
      for (final int count : freq) {
        final int w = Math.min(count, b - count);
        if (w != 0) {
          weight += w;
          ++types;
        }
      }
      if (weight >= b - 1 && weight >= 2 * (b - 1) - types) {
        groups[freq.length][0] = b;
        if (split(freq, freq.length - 1, groups, 1, 0, 0, max, 0)) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean test(final int[] p) {
    if (p.length == 0) {
      return true;
    }
    final int[] freq;
    if (mInput != Input.PARTS) {
      freq = p.clone();
    } else {
      freq = new int[p[0]];
      for (final int i : p) {
        ++freq[i - 1];
      }
    }
    final int[] parts = new int[mInput != Input.PARTS ? mN : p.length];
    final int max = Arrays.stream(freq).max().getAsInt();
    if (max == 1) {
      return true;
    }
    if (mRule == Rule.DISTINCT) {
      return distinct(freq, parts.length);
    }
    int k = 0;
    int distinct = 0;
    for (int count = max; count > 0; --count) {
      for (int i = 0; i < freq.length; ++i) {
        if (freq[i] == count) {
          ++distinct;
          Arrays.fill(parts, k, k + count, i + 1);
          k += count;
        }
      }
    }
    if (mRule != Rule.EQUAL_SUMS && (max > parts.length - max + 1 || (distinct < 32 && max > (1L << (distinct - 1))))) {
      return false;
    }
    final long total = Arrays.stream(parts).asLongStream().sum();
    for (int blocks = max; blocks <= parts.length; ++blocks) {
      if (mRule == Rule.DISTINCT_SUMS && (long) blocks * (blocks + 1) > 2 * total) {
        break;
      }
      if ((mRule != Rule.EQUAL_SUMS || total % blocks == 0) && place(parts, 0, 0, new long[blocks], total / blocks)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (mInput != Input.COMPOSITIONS) {
      return IntegerPartition.count(++mN, p -> test(p) == mAccept);
    }
    final IntegerPartition part = new IntegerPartition(++mN);
    Z count = Z.ZERO;
    int[] p;
    while ((p = part.next()) != null) {
      if (mRule == Rule.DISTINCT) {
        // Distinctness of blocks is invariant under relabeling.
        if (test(p) == mAccept) {
          Z ways = Functions.FACTORIAL.z(p.length);
          int run = 0;
          for (int i = 0; i < p.length; ++i) {
            run = i > 0 && p[i] == p[i - 1] ? run + 1 : 1;
            ways = ways.divide(run);
          }
          count = count.add(ways);
        }
      } else {
        final Permutation perm = new Permutation(p);
        int[] mult;
        while ((mult = perm.next()) != null) {
          if (test(mult) == mAccept) {
            count = count.add(1);
          }
        }
      }
    }
    return count;
  }
}
