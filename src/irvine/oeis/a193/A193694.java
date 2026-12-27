package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A193694 Triangle T(n,k), n&gt;=0, 1&lt;=k&lt;=C(n), read by rows: T(n,k) = number of elements incomparable to the k-th path in the poset of Dyck paths of semilength n ordered by inclusion.
 * @author Gregory Morse
 */
public class A193694 extends A193693 {

  @Override
  protected Z statistic(final int n) {
    return Functions.CATALAN.z(n).subtract(super.statistic(n));
  }
}
