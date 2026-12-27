package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.a369.A369932;

/**
 * A342557 T(n,m) is the number of unlabeled connected graphs without endpoints on m nodes with n edges, where T(n,m), m &lt;= n, is a triangle read by rows.
 * @author Gregory Morse
 */
public class A342557 extends A369932 {

  @Override
  protected Z count(final int n, final int k) {
    if (k == 0) {
      return Z.ZERO;
    }
    mGraphs.prepare(n, n);
    return mGraphs.count(k, n);
  }
}
