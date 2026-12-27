package irvine.oeis.a193;

import irvine.math.z.Z;

/**
 * A193692 Triangle T(n,k), n&gt;=0, 1&lt;=k&lt;=C(n), read by rows: T(n,k) = number of elements &gt;= k-th path in the poset of Dyck paths of semilength n ordered by inclusion.
 * @author Gregory Morse
 */
public class A193692 extends A193691 {

  @Override
  protected Z statistic(final int n) {
    return count(true);
  }
}
