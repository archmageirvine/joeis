package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341163 a(n) is the X-coordinate of the n-th point of the space filling curve A defined in Comments section; A341164 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A341163 extends LambdaSequence {

  /** Construct the sequence. */
  public A341163() {
    this(false);
  }

  /**
   * Select the coordinate of the curve.
   * @param y whether to return the vertical coordinate
   */
  protected A341163(final boolean y) {
    super(0, n -> coordinate(n, y));
  }

  private static Z coordinate(final long n, final boolean vertical) {
    long x = n & 1;
    long y = x;
    long side = 3;
    // The low bit selects a seed point. Each quaternary digit then selects
    // the corresponding translated or rotated copy of the preceding curve.
    for (long block = n >>> 1; block != 0; block >>>= 2, side *= 2) {
      switch ((int) (block & 3)) {
        case 1:
          y += x;
          x = side - x;
          break;
        case 2:
          y += side;
          break;
        case 3:
          y = side - x - y;
          x += side;
          break;
        default:
          break;
      }
    }
    return Z.valueOf(vertical ? y : x);
  }
}
