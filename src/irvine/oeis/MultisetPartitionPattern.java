package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

/**
 * MM-numbers selected by patterns in pairs of blocks, allowing empty blocks.
 * @author Gregory Morse
 */
public class MultisetPartitionPattern extends HeinzPartitionSequence {

  /**
   * Select a pattern in the blocks of the decoded partition.
   * @param accept condition on the blocks
   */
  protected MultisetPartitionPattern(final Predicate<int[][]> accept) {
    super(false, p -> {
      final int[][] blocks = new int[p.length][];
      for (int k = 0; k < p.length; ++k) {
        blocks[k] = partition(p[k]);
      }
      return accept.test(blocks);
    });
  }

  /** Nonempty blocks with all elements distinct across the partition. */
  protected static boolean isSetPartition(final int[][] blocks) {
    final Set<Integer> seen = new HashSet<>();
    for (final int[] b : blocks) {
      if (b.length == 0) {
        return false;
      }
      for (final int x : b) {
        if (!seen.add(x)) {
          return false;
        }
      }
    }
    return true;
  }

  /** Whether no permutation of the blocks gives a sorted concatenation. */
  protected static boolean unsortable(final int[][] blocks) {
    for (final int[] a : blocks) {
      for (final int[] b : blocks) {
        if (a != b && a.length > 0 && b.length > 0 && a[0] > b[b.length - 1] && b[0] > a[a.length - 1]) {
          return true;
        }
      }
    }
    return false;
  }

  /** Whether two members of one block lie strictly inside the range of another. */
  protected static boolean capturing(final int[][] blocks) {
    for (final int[] a : blocks) {
      if (a.length > 1) {
        for (final int[] b : blocks) {
          if (a != b) {
            for (int i = 1; i < b.length; ++i) {
              if (a[0] > b[i - 1] && a[a.length - 1] < b[i]) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }

  /** Test adjacent pairs in two blocks for nesting. */
  protected static boolean nesting(final int[][] blocks, final boolean weak) {
    for (final int[] a : blocks) {
      for (final int[] b : blocks) {
        if (a != b) {
          for (int i = 1; i < a.length; ++i) {
            for (int j = 1; j < b.length; ++j) {
              if (weak ? a[i] <= b[j] && b[j - 1] <= a[i - 1] : a[i] < b[j] && b[j - 1] < a[i - 1]) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }

  /** Test for strictly interleaved pairs in different blocks. */
  protected static boolean crossing(final int[][] blocks) {
    for (final int[] a : blocks) {
      for (final int[] b : blocks) {
        if (a != b && a.length > 1 && b.length > 1) {
          // The two outer endpoints may always be moved to the extremes.
          for (int i = 1; i < a.length; ++i) {
            for (int j = 0; j + 1 < b.length; ++j) {
              if (a[0] > b[j] && b[j] > a[i] && a[i] > b[b.length - 1]) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }
}
