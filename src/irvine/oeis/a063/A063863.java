package irvine.oeis.a063;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A063863 Theta series of A15 packing with respect to origin.
 * @author Gregory Morse
 */
public class A063863 extends Sequence0 {

  private final boolean mShifted;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param shifted measure from (0,1,2) instead of the origin
   */
  protected A063863(final boolean shifted) {
    mShifted = shifted;
  }

  /** Construct the sequence. */
  public A063863() {
    this(false);
  }

  // Count points of squared norm n in the coset (a,b,c) + 4Z^3.
  private long count(final int a, final int b, final int c) {
    final int r = Functions.SQRT.i(mN);
    long count = 0;
    for (int x = (a + r) % 4 - r; x <= r; x += 4) {
      final int t = mN - x * x;
      for (int y = (b + r) % 4 - r; y <= r; y += 4) {
        final int s = t - y * y;
        if (s >= 0) {
          final int z = Functions.SQRT.i(s);
          if (z * z == s) {
            if ((z & 3) == c) {
              ++count;
            }
            if (z != 0 && (-z & 3) == c) {
              ++count;
            }
          }
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    ++mN;
    // Group the eight translates up to signed permutations of the coordinates.
    return Z.valueOf(mShifted
      ? count(0, 0, 0) + count(0, 0, 2) + 2 * count(0, 1, 2) + 4 * count(1, 1, 2)
      : count(0, 0, 0) + count(2, 2, 2) + 6 * count(0, 1, 2));
  }
}
