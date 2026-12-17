package irvine.oeis;

import java.util.Arrays;
import java.util.function.Function;

import irvine.math.z.ZUtils;

/**
 * Irregular arrays formed from the prime indices of successive integers.
 * @author Gregory Morse
 */
public class PrimeIndexRows extends HeinzWords {

  /**
   * Construct an array from the prime indices in decreasing order.
   * @param offset sequence offset
   * @param row row transformation
   */
  protected PrimeIndexRows(final int offset, final Function<int[], int[]> row) {
    super(offset, p -> ZUtils.toZ(row.apply(p)));
  }

  /** Return the indices in increasing order. */
  protected static int[] reverse(final int[] p) {
    final int[] r = new int[p.length];
    for (int k = 0; k < p.length; ++k) {
      r[k] = p[p.length - 1 - k];
    }
    return r;
  }

  /** Omit rows with repeated factors. */
  protected static int[] squareFree(final int[] p) {
    for (int i = 1; i < p.length; ++i) {
      if (p[i] == p[i - 1]) {
        return new int[0];
      }
    }
    return reverse(p);
  }

  /** Differences between consecutive indices, optionally starting at zero. */
  protected static int[] differences(final int[] p, final boolean prepend) {
    final int[] r = new int[prepend ? p.length : Math.max(0, p.length - 1)];
    for (int k = 0; k < r.length; ++k) {
      r[k] = prepend ? p[k] - (k == 0 ? 0 : p[k - 1]) : p[k + 1] - p[k];
    }
    return r;
  }

  /** Differences plus one, followed by the last part. */
  protected static int[] augmented(final int[] p) {
    final int[] r = p.clone();
    for (int k = 1; k < p.length; ++k) {
      r[k - 1] -= p[k] - 1;
    }
    return r;
  }

  /** Starting value of each strictly increasing run. */
  protected static int[] minima(final int[] p) {
    final int[] r = new int[p.length];
    int j = 0;
    for (int k = 0; k < p.length; ++k) {
      if (k == 0 || p[k] == p[k - 1]) {
        r[j++] = p[k];
      }
    }
    return Arrays.copyOf(r, j);
  }

  /** Adjacent sums, optionally prepending one and subtracting one. */
  protected static int[] sums(final int[] p, final boolean adjusted) {
    final int[] r = new int[adjusted ? p.length : Math.max(0, p.length - 1)];
    for (int k = 0; k < r.length; ++k) {
      r[k] = adjusted ? p[k] + (k == 0 ? 0 : p[k - 1] - 1) : p[k] + p[k + 1];
    }
    return r;
  }

  /** Alternating partial sums with or without the initial zero. */
  protected static int[] alternating(final int[] p, final boolean trimmed) {
    final int[] r = new int[trimmed ? p.length : p.length + 1];
    int sum = 0;
    for (int k = 0; k < p.length; ++k) {
      sum = p[k] - sum;
      r[trimmed ? k : k + 1] = sum;
    }
    return r;
  }
}
