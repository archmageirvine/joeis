package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Binary cubic tensors uniquely determined by their plane sums or line sums.
 * @author Gregory Morse
 */
public final class LonesumTensors {

  private final List<List<Long>> mGroups;
  private final int[] mChoice;

  private LonesumTensors(final int n, final boolean weak) {
    if (n < 1 || n > 5) {
      throw new UnsupportedOperationException("Layer too large");
    }
    mChoice = new int[n];
    final Map<Long, List<Long>> groups = new HashMap<>();
    // Group layers by the margins known within each layer. The other
    // margins are sums of the encoded contributions over all layers.
    final long[] cells = new long[n * n];
    long unit = 1;
    for (int i = 0; i < cells.length; ++i) {
      cells[i] = unit;
      if (weak) {
        unit = Math.multiplyExact(unit, n + 1);
      }
    }
    for (int mask = 0; mask < 1 << cells.length; ++mask) {
      long lines = 0;
      long margins = 0;
      for (int i = 0; i < cells.length; ++i) {
        if ((mask & (1 << i)) != 0) {
          lines += cells[i];
        }
      }
      // A layer's total and all but its last row and column sums suffice.
      for (int j = 0; j < n - 1; ++j) {
        int row = 0;
        int col = 0;
        for (int k = 0; k < n; ++k) {
          row += (mask >>> (j * n + k)) & 1;
          col += (mask >>> (k * n + j)) & 1;
        }
        margins = margins * (n * n + 1) + row;
        margins = margins * (n * n + 1) + col;
      }
      final int total = Integer.bitCount(mask);
      final long key = weak ? margins * (n * n + 1) + total : total;
      groups.computeIfAbsent(key, k -> new ArrayList<>()).add(weak ? lines : margins);
    }
    mGroups = new ArrayList<>(groups.values());
  }

  private long unique(final int size) {
    if (size == 1) {
      return 1;
    }
    final long[] sums = new long[size];
    int used = 1;
    for (final int choice : mChoice) {
      final List<Long> group = mGroups.get(choice);
      for (int j = group.size() - 1; j >= 0; --j) {
        final long value = group.get(j);
        for (int k = 0; k < used; ++k) {
          sums[j * used + k] = sums[k] + value;
        }
      }
      used *= group.size();
    }
    Arrays.sort(sums);
    long count = 0;
    for (int j = 0; j < sums.length; ++j) {
      if ((j == 0 || sums[j] != sums[j - 1]) && (j + 1 == sums.length || sums[j] != sums[j + 1])) {
        ++count;
      }
    }
    return count;
  }

  private long count(final int depth, final int first, final int run, final int weight, final int size) {
    if (depth == mChoice.length) {
      return weight * unique(size);
    }
    long sum = 0;
    // Visit each multiset of layer groups once, with its multinomial weight.
    for (int j = first; j < mGroups.size(); ++j) {
      mChoice[depth] = j;
      final int copies = j == first ? run + 1 : 1;
      final int mult = weight * (depth + 1) / copies;
      sum = Math.addExact(sum, count(depth + 1, j, copies, mult, Math.multiplyExact(size, mGroups.get(j).size())));
    }
    return sum;
  }

  /**
   * Count tensors with the specified type of margins.
   * @param n side length
   * @param weak true for line sums, false for plane sums
   * @return count of uniquely determined tensors
   */
  public static Z count(final int n, final boolean weak) {
    return Z.valueOf(new LonesumTensors(n, weak).count(0, 0, 0, 1, 1));
  }
}
