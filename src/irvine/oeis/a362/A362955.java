package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a274.A274923;
import irvine.oeis.a307.A307110;

/**
 * A362955 a(n) is the x-coordinate of the n-th point in a square spiral mapped to a square grid rotated by Pi/4 using the distance-limited strip bijection described in A307110.
 * @author Gregory Morse
 */
public class A362955 extends Sequence0 {

  private final A274923 mY = new A274923();
  private final int mAxis;
  private long mN = -1;

  /**
   * Select the coordinate of the matched point.
   * @param axis 0 for x, 1 for y
   */
  protected A362955(final int axis) {
    mAxis = axis;
  }

  /** Construct the sequence. */
  public A362955() {
    this(0);
  }

  @Override
  public Z next() {
    final long m = Functions.SQRT.l(++mN);
    final long k = (m + 1) / 2;
    final long d = mN - 4 * k * k;
    final long x = d < -m ? k : d < 0 ? -k - d : d < m ? -k : d - 3 * k;
    return Z.valueOf(A307110.match(x, mY.next().longValueExact())[mAxis]);
  }
}
