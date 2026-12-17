package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;
import java.util.Arrays;

/**
 * A222345 T(n,k)=Number of length (n+k)X1 arrays of occupancy after each element moves up to +-k places including 0.
 * @author Gregory Morse
 */
public class A222345 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A222345() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // Match sources to destinations in sorted order. After i cells the
    // cumulative occupancy must lie between i-k and i+k, and this suffices.
    final int size = n + k;
    final Z[] counts = new Z[size + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int i = 1; i <= size; ++i) {
      Z sum = Z.ZERO;
      for (int j = Math.max(0, i - k - 1); j <= Math.min(size, i + k); ++j) {
        sum = sum.add(counts[j]);
        counts[j] = j < i - k ? Z.ZERO : sum;
      }
    }
    return counts[size];
  }
}
