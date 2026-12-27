package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a274.A274923;

/**
 * A367895 a(n) is the x-coordinate of the n-th point in a square spiral mapped to a square grid rotated by Pi/4 using the variant of the distance-limited strip bijection described in A367150.
 * @author Gregory Morse
 */
public class A367895 extends Sequence0 {

  private final A274923 mY = new A274923();
  private final int mAxis;
  private final int mSector;
  private long mN = -1;

  /**
   * Select the strip symmetry and output coordinate.
   * @param sector 0 for no symmetry, 1 or -1 for complementary octants
   * @param axis 0 for x, 1 for y
   */
  protected A367895(final int sector, final int axis) {
    mSector = sector;
    mAxis = axis;
  }

  /** Construct the sequence. */
  public A367895() {
    this(0, 0);
  }

  @Override
  public Z next() {
    final long m = Functions.SQRT.l(++mN);
    final long k = (m + 1) / 2;
    final long d = mN - 4 * k * k;
    final long x = d < -m ? k : d < 0 ? -k - d : d < m ? -k : d - 3 * k;
    return Z.valueOf(A367150.minimize(x, mY.next().longValueExact(), mSector)[mAxis]);
  }
}
