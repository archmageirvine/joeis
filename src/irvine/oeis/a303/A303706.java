package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000328;

/**
 * A303706 a(n) is the number of lattice points in a Cartesian grid between an equilateral triangle and an inscribed circle of radius n; one of the side of triangle is perpendicular to the X-axis; the circle's center is at the origin.
 * @author Gregory Morse
 */
public class A303706 extends Sequence1 {

  private final A000328 mDisk = new A000328();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    // The point (-n, 0) is on both boundaries.
    long triangle = 0;
    for (long x = 1; x < 3 * mN; ++x) {
      triangle += 2 * Functions.SQRT.l((x * x - 1) / 3) + 1;
    }
    return Z.valueOf(triangle + 1).subtract(mDisk.a(mN));
  }
}
