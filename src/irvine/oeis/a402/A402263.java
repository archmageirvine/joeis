package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402263 Number of key comparisons to sort all n! permutations of n distinct elements by dual pivot quicksort algorithm of Sedgewick and Wayne.
 * @author Sean A. Irvine
 */
public class A402263 extends Sequence0 {

  private Z mF = Z.ONE;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ZERO;
    }
    mF = mF.multiply(mN);
    if (mN == 2) {
      return Z.FOUR;
    }
    if (mN == 3) {
      return Z.valueOf(22);
    }
    return Functions.HARMONIC.q(mN).multiply(2 * mN + 2).subtract(new Q(36 * mN + 1, 10)).multiply(mF).toZ();
  }
}
