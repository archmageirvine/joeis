package irvine.oeis.a332;

import irvine.oeis.GridCurve;

/**
 * A332380 a(n) is the X-coordinate of the n-th point of the Peano curve. Sequence A332381 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A332380 extends GridCurve {

  /** Construct the sequence. */
  public A332380() {
    this(false);
  }

  /**
   * Select the coordinate of the curve.
   * @param y whether to return the vertical coordinate
   */
  protected A332380(final boolean y) {
    super(y);
  }

  private static final int[] ROTATIONS = {0, 1, 0, 3, 2, 3, 0, 1, 0};

  @Override
  protected int direction(final long n) {
    int direction = 0;
    for (long k = n; k != 0; k /= ROTATIONS.length) {
      direction += ROTATIONS[(int) (k % ROTATIONS.length)];
    }
    return direction & 3;
  }
}
