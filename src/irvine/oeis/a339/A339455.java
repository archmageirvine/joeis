package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A339455 a(n) is the X-coordinate of the n-th point of the space filling curve H defined in Comments section; A339456 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A339455 extends LambdaSequence {

  /** Construct the sequence. */
  public A339455() {
    this(false);
  }

  /**
   * Select the coordinate of the curve.
   * @param vertical whether to return the vertical coordinate
   */
  protected A339455(final boolean vertical) {
    super(0, n -> coordinate(n, vertical));
  }

  private static Z coordinate(final long index, final boolean vertical) {
    long width = 1;
    // L(2w) = 4 L(w) + 4w, with L(1) = 1.
    while (Z.valueOf(width).multiply(3 * width - 2).compareTo(Z.valueOf(index)) < 0) {
      width *= 2;
    }
    long n = index;
    long x = 0;
    long y = 0;
    while (width > 1) {
      width /= 2;
      // Each smaller curve ends at (width, 0). The three bridges go
      // northwest, south, and northwest, with lengths width, 2*width, width.
      final long steps = width * (3 * width - 2);
      for (int k = 0; k < 3 && n > steps; ++k) {
        n -= steps;
        x += width;
        final boolean south = k == 1;
        final long bridge = south ? 2 * width : width;
        final long move = Math.min(n, bridge);
        if (!south) {
          x -= move;
        }
        y += south ? -move : move;
        n -= move;
        if (n == 0) {
          return Z.valueOf(vertical ? y : x);
        }
      }
    }
    return Z.valueOf(vertical ? y : x + n);
  }
}
