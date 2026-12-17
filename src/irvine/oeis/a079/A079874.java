package irvine.oeis.a079;

import irvine.oeis.FiniteSequence;

/**
 * A079874 Number of configurations in the Classic Lights Out puzzle with n lights on.
 * @author Georg Fischer
 */
public class A079874 extends FiniteSequence {

  // The symmetric move matrix has image perpendicular to its kernel.
  // Average (1+x)^(25-w) (1-x)^w over the zero-effect press patterns.
  private static int[] weights() {
    final int[] counts = new int[26];
    int size = 0;
    for (int first = 0; first < 32; ++first) {
      int prev = 0;
      int row = first;
      int weight = 0;
      for (int i = 0; i < 5; ++i) {
        weight += Integer.bitCount(row);
        // The next row of presses is forced by clearing this row.
        final int next = (prev ^ row ^ (row << 1) ^ (row >>> 1)) & 31;
        prev = row;
        row = next;
      }
      if (row == 0) {
        ++size;
        final int[] poly = new int[26];
        poly[0] = 1;
        for (int i = 0; i < 25; ++i) {
          for (int k = i + 1; k > 0; --k) {
            poly[k] += i < weight ? -poly[k - 1] : poly[k - 1];
          }
        }
        for (int k = 0; k < counts.length; ++k) {
          counts[k] += poly[k];
        }
      }
    }
    for (int k = 0; k < counts.length; ++k) {
      counts[k] /= size;
    }
    return counts;
  }

  /** Construct the sequence. */
  public A079874() {
    super(0, FINITE, weights());
  }
}
