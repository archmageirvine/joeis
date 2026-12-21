package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;

/**
 * Refine each part separately into distinct parts, with no part reused across refinements.
 * @author Gregory Morse
 */
public final class DisjointPartitionRefinements {

  private DisjointPartitionRefinements() { }

  private static int search(final int[] p, final int k, final int remaining, final int max, final BitSet used, final int limit) {
    if (remaining == 0) {
      return k == p.length ? 1 : search(p, k + 1, p[k], p[k], used, limit);
    }
    int count = 0;
    for (int j = Math.min(remaining, max); j > 0 && (long) j * (j + 1L) / 2 >= remaining; --j) {
      if (!used.get(j)) {
        used.set(j);
        count += search(p, k, remaining - j, j - 1, used, limit - count);
        used.clear(j);
        if (count == limit) {
          break;
        }
      }
    }
    return count;
  }

  /**
   * Count ordered choices, stopping once the requested threshold is reached.
   * @param parts positive parts
   * @param limit positive threshold
   * @return count capped at the threshold
   */
  public static int count(final int[] parts, final int limit) {
    final int[] p = parts.clone();
    Arrays.sort(p);
    long sum = 0;
    for (int i = 0; i < p.length; ++i) {
      sum += p[i];
      if (sum < (i + 1L) * (i + 2L) / 2) {
        return 0;
      }
    }
    return search(p, 0, 0, 0, new BitSet(), limit);
  }

  /** Number of nontrivial choices, capped at two. */
  public static int proper(final int[] p) {
    final int trivial = HeinzPartitionSequence.distinct(p) ? 1 : 0;
    return count(p, 2 + trivial) - trivial;
  }

  /** Test for distinct multiplicities. */
  public static boolean wilf(final int[] p) {
    return HeinzPartitionSequence.distinct(PartitionStatisticsSequence.runs(p));
  }

  /** Test whether the multiplicities admit disjoint refinements. */
  public static boolean lookAndSay(final int[] p) {
    return count(PartitionStatisticsSequence.runs(p), 1) != 0;
  }

  /** Multiplicities in the conjugate are the positive drops between successive parts. */
  private static int[] drops(final int[] p) {
    if (p.length == 0) {
      return p;
    }
    final int[] d = HeinzPartitionSequence.differences(p, true);
    int k = 0;
    for (final int v : d) {
      if (v != 0) {
        d[k++] = -v;
      }
    }
    return Arrays.copyOf(d, k);
  }

  /** Count section-sum preimages up to the given threshold. */
  public static int sections(final int[] p, final int limit) {
    return count(drops(p), limit);
  }

  /** Test for distinct positive drops. */
  public static boolean conjugateWilf(final int[] p) {
    return HeinzPartitionSequence.distinct(drops(p));
  }
}
