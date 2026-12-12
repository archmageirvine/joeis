package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401318 Odd integers b &gt;= 5 coprime to 6 such that the odd-greedy Egyptian fraction expansion of 6/b has a record number of terms.
  * @author Sean A. Irvine
 */
public class A401318 extends Sequence1 {

  private long mN = 3;
  private long mMax = 0;

  private long steps(Z b) {
    Z a = Z.SIX;
    long c = 0;
    while (a.signum() > 0) {
      final Z n = a.add(b).subtract(1).divide(a).setBit(0);
      a = a.multiply(n).subtract(b);
      b = b.multiply(n);
      if (a.signum() > 0) {
        final Z g = Functions.GCD.z(a, b);
        a = a.divide(g);
        b = b.divide(g);
      }
      ++c;
    }
    return c;
  }

  @Override
  public Z next() {
    while (true) {
      mN += 2;
      if (mN % 3 != 0) {
        final long s = steps(Z.valueOf(mN));
        if (s > mMax) {
          mMax = s;
          return Z.valueOf(mN);
        }
      }
    }
  }
}
