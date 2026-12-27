package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A401954 Number of key comparisons to sort all n! permutations of n elements by Yaroslavskiy's dual-pivot quicksort.
 * @author Sean A. Irvine
 */
public class A401954 extends Sequence0 {

  private static final Q Q32 = new Q(3, 2);
  private Z mF = Z.ONE;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ZERO;
    }
    mF = mF.multiply(mN);
    if (mN == 2) {
      return Z.TWO;
    }
    if (mN == 3) {
      return Z.valueOf(20);
    }
    return Functions.HARMONIC.q(mN + 1).multiply(mN + 1).multiply(19).divide(10).subtract(new Q(711 * mN + 711, 200)).add(Q32).multiply(mF).toZ();
  }
}
