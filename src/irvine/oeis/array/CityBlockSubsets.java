package irvine.oeis.array;

import irvine.math.z.Z;

/**
 * City block matches on small boards, combining the supports of individual values.
 * @author Gregory Morse
 */
public class CityBlockSubsets extends CityBlockMatches {

  private final int mMin;
  private final int mMax;

  /**
   * Construct the array by antidiagonals.
   * @param min smallest allowed entry
   * @param max largest allowed entry
   */
  public CityBlockSubsets(final int min, final int max) {
    super(min, max);
    mMin = min;
    mMax = max;
  }

  private static int[] neighbors(final int width, final int size, final int z) {
    final int[] masks = new int[size];
    for (int i = 0; i < size; ++i) {
      for (int j = 0; j < size; ++j) {
        if (Math.abs(i / width - j / width) + Math.abs(i % width - j % width) == z) {
          masks[i] |= 1 << j;
        }
      }
    }
    return masks;
  }

  private static boolean valid(final int mask, final int[] neighbors) {
    for (int s = mask; s != 0; s &= s - 1) {
      if ((neighbors[Integer.numberOfTrailingZeros(s)] & mask) == 0) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    // Even unrestricted assignments fit in a long: 8^20 and 7^22
    // are both below 2^63. Use the strip algorithm for larger rectangles.
    if ((long) i * j > (mMax < 7 ? 22 : 20) || mMax > 7 || mMax < 2) {
      return super.matrixElement(i, j);
    }
    final int size = i * j;
    final int full = (1 << size) - 1;
    final int[] one = neighbors(i, size, 1);
    long[] counts = new long[full + 1];
    for (int mask = 0; mask <= full; ++mask) {
      if (valid(mask, one)) {
        counts[mask] = 1;
      }
    }
    if (mMin == 0) {
      // Zeros can occupy any subset of the available cells.
      for (int bit = 1; bit <= full; bit <<= 1) {
        for (int mask = 0; mask <= full; ++mask) {
          if ((mask & bit) != 0) {
            counts[mask] += counts[mask ^ bit];
          }
        }
      }
    }
    for (int z = Math.min(mMax, i + j - 2); z > 2; --z) {
      final int[] near = neighbors(i, size, z);
      final long[] next = counts.clone();
      for (int mask = 1; mask <= full; ++mask) {
        if (valid(mask, near)) {
          final int free = full ^ mask;
          for (int s = free; s != 0; s = (s - 1) & free) {
            next[mask | s] += counts[s];
          }
          next[mask] += counts[0];
        }
      }
      counts = next;
    }
    final int[] two = neighbors(i, size, 2);
    long total = 0;
    for (int mask = 0; mask <= full; ++mask) {
      if (valid(mask, two)) {
        total += counts[full ^ mask];
      }
    }
    return Z.valueOf(total);
  }
}
