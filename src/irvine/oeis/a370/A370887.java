package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A370887 Square array read by descending antidiagonals: T(n,k) is the number of subgroups of the elementary abelian group of order A000040(k)^n for n &gt;= 0 and k &gt;= 1.
 * @author Gregory Morse
 */
public class A370887 extends Sequence0 {

  private int mN = 0;
  private long mDiagonal = 0;

  @Override
  public Z next() {
    final Z q = Functions.PRIME.z(mDiagonal - mN + 1);
    Z a = Z.ONE;
    if (mN > 0) {
      Z b = Z.ONE;
      a = Z.TWO;
      Z power = q;
      for (int k = 2; k <= mN; ++k) {
        final Z next = a.multiply2().add(power.subtract(1).multiply(b));
        b = a;
        a = next;
        power = power.multiply(q);
      }
    }
    if (mN == mDiagonal) {
      ++mDiagonal;
      mN = 0;
    } else {
      ++mN;
    }
    return a;
  }
}
