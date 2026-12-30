package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.a140.A140945;

/**
 * A361355 Triangle read by rows: T(n,k) is the number of simple series-parallel matroids on [n] with rank k, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A361355 extends A140945 {

  @Override
  public Z triangleElement(final int n, final int k) {
    return mSimple.get(n).coeff(k);
  }
}
