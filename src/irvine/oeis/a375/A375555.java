package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.a181.A181937;

/**
 * A375555 Triangle read by rows: T(n, k) = abs(A181937(k, n)), where A181937 are the Andr\u00e9 numbers, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A375555 extends A181937 {

  @Override
  protected Z entry(final int n, final int k) {
    return k == 0 ? Z.ONE : get(k, n);
  }
}
