package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A323258 a(n) is the X-coordinate of the n-th point of a variation on Wunderlich's serpentine type 010 101 010 curve (starting at the origin and occupying the first quadrant).
 * @author Gregory Morse
 */
public class A323258 extends Sequence1 {

  private static final int[] ROTATIONS = {0, 1, 0, 3, 2, 3, 0, 1, 0};
  private final boolean mY;
  private long mN = 0;

  /**
   * Select the coordinate.
   * @param y use the vertical coordinate
   */
  protected A323258(final boolean y) {
    mY = y;
  }

  /** Construct the sequence. */
  public A323258() {
    this(false);
  }

  @Override
  public Z next() {
    long n = mN++;
    long y = n / 3 % 3;
    long x = y == 1 ? 2 - n % 3 : n % 3;
    for (long side = 3; (n /= 9) != 0; side *= 3) {
      final int d = (int) (n % 9);
      for (int k = 0; k < ROTATIONS[d]; ++k) {
        final long t = x;
        x = side - 1 - y;
        y = t;
      }
      x += side * (d / 3);
      y += side * (d / 3 == 1 ? 2 - d % 3 : d % 3);
    }
    return Z.valueOf(mY ? y : x);
  }
}
