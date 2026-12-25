package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Resistance statistics for binary words and compositions.
 * @author Gregory Morse
 */
public final class BinaryWordResistance {

  private int[] mWork = new int[16];

  private void prepare(final int length) {
    if (mWork.length < length) {
      mWork = new int[length];
    }
  }

  private int runIterations(int length) {
    int steps = 0;
    while (length > 1) {
      int out = 0;
      int value = mWork[0];
      int count = 1;
      for (int k = 1; k < length; ++k) {
        final int next = mWork[k];
        if (next == value) {
          ++count;
        } else {
          mWork[out++] = count;
          value = next;
          count = 1;
        }
      }
      mWork[out] = count;
      length = out + 1;
      ++steps;
    }
    return steps;
  }

  /**
   * Count run-length reductions from a word given by its initial run lengths.
   * @param lengths initial run lengths
   * @param size number of run lengths
   * @return resistance of the composition itself
   */
  public int compositionRuns(final int[] lengths, final int size) {
    prepare(size);
    System.arraycopy(lengths, 0, mWork, 0, size);
    return runIterations(size);
  }

  /**
   * Count cuts-resistance of a finite word over any alphabet of integer values.
   * @param values word
   * @param size word length
   * @return number of cuts needed
   */
  public int compositionCuts(final int[] values, final int size) {
    prepare(size);
    System.arraycopy(values, 0, mWork, 0, size);
    int length = size;
    int steps = 0;
    while (length > 0) {
      int out = 0;
      int previous = mWork[0];
      for (int k = 1; k < length; ++k) {
        final int value = mWork[k];
        if (value == previous) {
          mWork[out++] = value;
        }
        previous = value;
      }
      length = out;
      ++steps;
    }
    return steps;
  }

  private int binaryRuns(final Z n, final int width) {
    if (width <= 1) {
      return 0;
    }
    prepare(width);
    int last = -1;
    int length = 0;
    int count = 0;
    for (int k = width - 1; k >= 0; --k) {
      final int bit = n.testBit(k) ? 1 : 0;
      if (bit != last && count > 0) {
        mWork[length++] = count;
        count = 0;
      }
      last = bit;
      ++count;
    }
    mWork[length++] = count;
    return 1 + runIterations(length);
  }

  /**
   * Runs-resistance with the singleton convention of A318928.
   * @param n positive integer
   * @return resistance
   */
  public Z runs(final Z n) {
    return Z.valueOf(Math.max(1, binaryRuns(n, n.bitLength())));
  }

  /**
   * Runs-resistance after discarding the leading binary digit.
   * @param n positive integer
   * @return resistance
   */
  public Z runsWithoutLeadingDigit(final Z n) {
    return Z.valueOf(binaryRuns(n, n.bitLength() - 1));
  }

  private static int walkRange(final Z n, final int width) {
    int min = 0;
    int max = 0;
    int height = 0;
    for (int k = width - 1; k >= 0; --k) {
      height += n.testBit(k) ? 1 : -1;
      min = Math.min(min, height);
      max = Math.max(max, height);
    }
    return max - min;
  }

  /**
   * Cuts-resistance of the ordinary binary expansion, including the digit zero.
   * @param n input
   * @return resistance
   */
  public static Z cuts(final Z n) {
    return Z.valueOf(walkRange(n, Math.max(1, n.bitLength())));
  }

  /**
   * Cuts-resistance of the suffix after the leading binary digit.
   * @param n positive integer
   * @return resistance
   */
  public static Z cutsWithoutLeadingDigit(final Z n) {
    return Z.valueOf(walkRange(n, n.bitLength() - 1));
  }

  /**
   * Difference between runs- and cuts-resistance.
   * @param n input
   * @return difference, with zero used at index zero
   */
  public Z difference(final Z n) {
    return n.isZero() ? Z.ZERO : Z.valueOf(binaryRuns(n, n.bitLength()) - walkRange(n, n.bitLength()));
  }

  /**
   * Difference between runs- and cuts-resistance on machine-sized indices.
   * @param n nonnegative input
   * @return difference
   */
  public int difference(final long n) {
    if (n <= 1) {
      return n == 0 ? 0 : -1;
    }
    final int width = Long.SIZE - Long.numberOfLeadingZeros(n);
    prepare(width);
    int min = 0;
    int max = 0;
    int height = 0;
    int last = 1;
    int out = 0;
    int count = 0;
    for (int k = width - 1; k >= 0; --k) {
      final int bit = (int) (n >>> k) & 1;
      height += 2 * bit - 1;
      min = Math.min(min, height);
      max = Math.max(max, height);
      if (bit != last) {
        mWork[out++] = count;
        count = 0;
        last = bit;
      }
      ++count;
    }
    mWork[out] = count;
    return 1 + runIterations(out + 1) - (max - min);
  }

  /**
   * Delete one symbol from each run.
   * @param n input
   * @return binary value of the remaining word, or -1 for an empty word
   */
  public static Z shortenRuns(final Z n) {
    Z result = Z.ZERO;
    boolean empty = true;
    boolean last = true;
    for (int k = n.bitLength() - 2; k >= 0; --k) {
      final boolean bit = n.testBit(k);
      if (bit == last) {
        result = result.multiply2().add(bit ? 1 : 0);
        empty = false;
      }
      last = bit;
    }
    return empty ? Z.NEG_ONE : result;
  }

  private static Z confined(final int n, final int width) {
    if (width < 0) {
      return Z.ZERO;
    }
    if (width == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z[] row = new Z[width + 1];
    Z[] next = new Z[width + 1];
    Arrays.fill(row, Z.ONE);
    for (int k = 0; k < n; ++k) {
      next[0] = row[1];
      for (int j = 1; j < width; ++j) {
        next[j] = row[j - 1].add(row[j + 1]);
      }
      next[width] = row[width - 1];
      final Z[] t = row;
      row = next;
      next = t;
    }
    Z total = Z.ZERO;
    for (final Z value : row) {
      total = total.add(value);
    }
    return total;
  }

  /**
   * Count words, or compositions, with the specified cuts-resistance.
   * @param n word length or composition weight
   * @param k cuts-resistance
   * @param compositions count compositions rather than binary words
   * @return count
   */
  public static Z cutsCount(final int n, final int k, final boolean compositions) {
    // A word of range r fits into k-r+1 translations of a width-k interval.
    final Z count = confined(n, k).subtract(confined(n, k - 1).multiply2()).add(confined(n, k - 2));
    return compositions && n != 0 ? count.divide2() : count;
  }

}
