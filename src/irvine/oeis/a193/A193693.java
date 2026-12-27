package irvine.oeis.a193;

import irvine.math.z.Z;

/**
 * A193693 Triangle T(n,k), n&gt;=0, 1&lt;=k&lt;=C(n), read by rows: T(n,k) = number of elements comparable to the k-th path in the poset of Dyck paths of semilength n ordered by inclusion.
 * @author Gregory Morse
 */
public class A193693 extends A193691 {

  @Override
  protected Z statistic(final int n) {
    return count(false).add(count(true)).subtract(1);
  }
}
