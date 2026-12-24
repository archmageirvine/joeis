package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403539 Number of key comparisons to sort all n! permutations of n elements by Sedgewick's dual-pivot quicksort.
 * @author Sean A. Irvine
 */
public class A403539 extends Sequence0 {

  private static final Q C1 = new Q(32, 15);
  private static final Q C2 = new Q(856, 225);
  private static final Q C3 = new Q(3, 2);
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN <= 3) {
      return mN <= 1 ? Z.ZERO : mN == 2 ? Z.FOUR : Z.valueOf(24);
    }
    return Functions.HARMONIC.q(mN + 1).multiply(mN + 1).multiply(C1).subtract(C2.multiply(mN + 1)).add(C3).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
