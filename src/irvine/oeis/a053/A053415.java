package irvine.oeis.a053;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A053415 Circle numbers (version 3): a(n) = number of points (i,j), i,j integers, contained in a circle of diameter n, centered at (1/2, 1/2).
 * @author Sean A. Irvine
 */
public class A053415 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Double the coordinates and use symmetry to count only positive odd coordinates.
    long count = 0;
    final long r = mN * mN;
    for (long x = 1; x * x < r; x += 2) {
      count += (Functions.SQRT.l(r - x * x) + 1) / 2;
    }
    return Z.valueOf(count).shiftLeft(2);
  }
}
