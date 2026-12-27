package irvine.oeis.a394;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A394614 Irregular triangle read by rows: T(n,k) is the number of rooted binary time-consistent leaf-labeled galled trees with n leaves and exactly k galls, 0 &lt;= k &lt;= floor((n-1)/2).
 * @author Sean A. Irvine
 */
public class A394614 extends Sequence1 {

  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (2 * ++mM >= mN) {
      ++mN;
      mM = 0;
    }
    // Lagrange inversion of x = A*(1-A/2-y*A^2/(2*(1-A)^2)).
    // Extract y^k first; the remaining factors are (1-t/2)^(-n-k) (1-t)^(-2k).
    final int d = mN - 1 - 2 * mM;
    Z sum = Z.ZERO;
    for (int i = 0; i <= d; ++i) {
      final Z c = Binomial.binomial(mN + mM + d - i - 1, d - i);
      sum = sum.add(c.multiply(Binomial.binomial(2L * mM + i - 1, i)).shiftLeft(i));
    }
    return sum.multiply(Binomial.binomial(mN + mM - 1, mM)).multiply(Functions.FACTORIAL.z(mN - 1)).shiftRight(d + mM);
  }
}
