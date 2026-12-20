package irvine.oeis.a053;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A053596 Open 3-dimensional ball numbers (version 4): a(n) is the number of integer points (i,j,k) contained in an open ball of diameter n, centered at (1/2, 1/2, 1/2).
 * @author Sean A. Irvine
 */
public class A053596 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Double the coordinates and use symmetry to count only positive odd coordinates.
    long count = 0;
    final long r = mN * mN;
    for (long x = 1; x * x < r; x += 2) {
      final long s = r - x * x;
      for (long y = 1; y * y < s; y += 2) {
        count += (Functions.SQRT.l(s - y * y) + 1) / 2;
      }
    }
    return Z.valueOf(count).shiftLeft(3);
  }
}
