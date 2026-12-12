package irvine.oeis.a375;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A375873 A family of triangles T(m), m &gt;= 0, read by triangles and then by rows; let P(m) be the triangle made up of the first m+1 rows of Pascal's triangle (A007318), R(m) (respectively L(m)) be P(m) rotated to the right (respectively to the left), T(m)(n, k) = gcd(P(m)(n, k), R(m)(n, k), L(m)(n, k)).
 * @author Gregory Morse
 */
public class A375873 extends Sequence0 {
  private long mSide = 0;
  private long mRow = 0;
  private long mColumn = -1;

  @Override
  public Z next() {
    if (++mColumn > mRow) {
      mColumn = 0;
      if (++mRow > mSide) {
        ++mSide;
        mRow = 0;
      }
    }
    final long x = mRow - mColumn;
    final long y = mColumn;
    final long z = mSide - mRow;
    return Binomial.binomial(x + y, y).gcd(Binomial.binomial(x + z, z)).gcd(Binomial.binomial(y + z, z));
  }
}
