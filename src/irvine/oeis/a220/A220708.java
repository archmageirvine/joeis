package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A220708 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two horizontal and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220708 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A220708() {
    super(1);
  }

  private static void add(final Z[] counts, final int state, final Z value) {
    counts[state] = counts[state] == null ? value : counts[state].add(value);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // Sweep antidiagonals from top to bottom. A linked cell must have
    // one horizontal and one antidiagonal edge. Incoming edges determine
    // both outgoing edges unless the cell may also be left isolated.
    final int width = Math.min(n, k);
    if (width > 29) {
      throw new UnsupportedOperationException();
    }
    final int carry = 1 << width;
    Z[] counts = new Z[2 * carry];
    counts[0] = Z.ONE;
    for (int d = 0; d < n + k - 1; ++d) {
      for (int r = Math.max(0, d - k + 1); r <= Math.min(d, n - 1); ++r) {
        final int c = d - r;
        // A horizontal edge reaches the same row on the next diagonal.
        final int bit = 1 << (r % width);
        final Z[] next = new Z[counts.length];
        for (int s = 0; s < counts.length; ++s) {
          if (counts[s] != null) {
            if ((s & (bit | carry)) == 0) {
              add(next, s, counts[s]);
            }
            if ((c + 1 < k || (s & bit) != 0) && ((r + 1 < n && c > 0) || (s & carry) != 0)) {
              add(next, s ^ bit ^ carry, counts[s]);
            }
          }
        }
        counts = next;
      }
    }
    return counts[0];
  }
}
