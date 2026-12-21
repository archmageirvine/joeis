package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Split positive parts into blocks of equal weight.
 * @author Gregory Morse
 */
public final class EqualBlockSums {

  private EqualBlockSums() { }

  private static boolean fill(final int[] parts, final int pos, final int[] room, final int target) {
    if (pos < 0) {
      return true;
    }
    final int v = parts[pos];
    if (v == 1) {
      return true;
    }
    for (int j = 0; j < room.length; ++j) {
      if (room[j] == v) {
        // Swap this part with the remaining contents of this block in any solution.
        room[j] = 0;
        final boolean ok = fill(parts, pos - 1, room, target);
        room[j] = v;
        return ok;
      }
    }
    for (int j = 0; j < room.length; ++j) {
      if (room[j] > v && (j == 0 || room[j] != room[j - 1])) {
        room[j] -= v;
        if (fill(parts, pos - 1, room, target)) {
          return true;
        }
        room[j] += v;
        // The unused blocks are interchangeable.
        if (room[j] == target) {
          break;
        }
      }
    }
    return false;
  }

  /** Whether the parts admit k nonempty blocks of equal sum. */
  public static boolean split(final int[] parts, final int k) {
    if (k < 1 || k > parts.length) {
      return k == 0 && parts.length == 0;
    }
    if (k == 1) {
      return true;
    }
    if (k == 2) {
      return CompositionWordFilter.equalSplit(parts);
    }
    final int sum = Arrays.stream(parts).sum();
    if (sum % k != 0 || Arrays.stream(parts).max().getAsInt() > sum / k) {
      return false;
    }
    final int[] sorted = parts.clone();
    Arrays.sort(sorted);
    final int[] room = new int[k];
    Arrays.fill(room, sum / k);
    return fill(sorted, sorted.length - 1, room, sum / k);
  }

  /** Largest number of nonempty blocks having the same sum. */
  public static int maximum(final int[] parts) {
    for (int k = parts.length; k > 1; --k) {
      if (split(parts, k)) {
        return k;
      }
    }
    return parts.length == 0 ? 0 : 1;
  }

  /** Count integer partitions admitting such a split. */
  public static Z count(final int n, final int k) {
    if (n == 0) {
      return k == 0 ? Z.ONE : Z.ZERO;
    }
    if (k <= 0 || n % k != 0) {
      return Z.ZERO;
    }
    if (k == 1) {
      return Functions.PARTITIONS.z(n);
    }
    // No part can be larger than the weight of an entire block.
    final IntegerPartition partitions = new IntegerPartition(n, n / k);
    Z count = Z.ZERO;
    int[] parts;
    while ((parts = partitions.next()) != null) {
      if (split(parts, k)) {
        count = count.add(1);
      }
    }
    return count;
  }
}
