package irvine.oeis.a400;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000041;

/**
 * A400455 Number of 3-dimensional vector partitions of (n, n, n) in which every part has at least one zero coordinate and at least one part has exactly two nonzero coordinates.
 * @author Gregory Morse
 */
public class A400455 extends Sequence0 {

  private final A000041 mPartitions = new A000041();
  private Z[] mBoundary = {};
  private int mN = -1;

  private void extend(final int size) {
    final int square = Math.multiplyExact(size, size);
    final Z[] counts = new Z[Math.multiplyExact(square, size)];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int a = 0; a < size; ++a) {
      for (int b = 0; b < size; ++b) {
        for (int c = 0; c < size; ++c) {
          if (a == 0 && b == 0 && c == 0 || a != 0 && b != 0 && c != 0) {
            continue;
          }
          // Unbounded multiplicity of the new part (a,b,c).
          final int step = a * square + b * size + c;
          for (int x = a; x < size; ++x) {
            for (int y = b; y < size; ++y) {
              final int start = x * square + y * size;
              for (int k = start + c; k < start + size; ++k) {
                counts[k] = counts[k].add(counts[k - step]);
              }
            }
          }
        }
      }
    }
    mBoundary = new Z[size];
    for (int n = 0; n < size; ++n) {
      mBoundary[n] = counts[n * (square + size + 1)];
    }
  }

  @Override
  public Z next() {
    if (++mN >= mBoundary.length) {
      extend(mN + 1 + mN / 4);
    }
    // Axis parts alone form three independent partitions of n.
    return mBoundary[mN].subtract(mPartitions.next().pow(3));
  }
}
